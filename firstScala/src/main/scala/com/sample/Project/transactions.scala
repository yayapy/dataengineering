package com.sample.Project
import scala.io.{Source, StdIn}
import scala.util.Using
import io.circe.parser._
import io.circe.generic.auto._
import io.circe.{Decoder, Error}
import io.circe.syntax._

import java.sql.{Connection, DriverManager, PreparedStatement}
import scala.collection.mutable
import scala.collection.parallel.CollectionConverters._
import scala.util.control.Breaks.{break, breakable}

/**
 * ClassName     : transactions
 * Package       : com.sample.Project
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 9:50 p.m. 
 * @Version : 1.0   
 */
object transactions {



  def main(args: Array[String]): Unit = {

    try {

      if (AppConfig.INITIAL) {
        // initial process, skip if already done
        //read data from file
        val lineList: List[String] = readFileToList(AppConfig.FILENAME_TRANS)
        //parse json from data lines
        val jsonList = lineList.par.map(parseJsonLine).toList
        //filter out success json lines
        val successfulTransactions: List[Transaction] = jsonList.par.collect {
          case Right(tx) => tx
          case Left(error) =>
            println(s"Skipping line due to JSON parsing error: ${error.getMessage}")
            throw new RuntimeException("Logged, not collected") // Collect expects one type, throw to exit the collection logic.
        }.collect { case tx: Transaction => tx }.toList

        val transDetailList = successfulTransactions.par.collect(flattenTransaction2).toList.flatten
        Class.forName(AppConfig.DB_DRIVER)
        uploadToMySQL(transDetailList)
        generateCoPurchaseFrequency()
      }

      val products: Map[String, String] = loadProductData(AppConfig.FILENAME_PRODUCTS)
      val records: List[TableRecord] = fetchTop5(AppConfig.TEST_LIMIT)
      println("\n--- Interactive Product Co-occurrence Analysis ---")
      breakable{
        while (true) {
          print("Enter a Product ID (itemA) to find related co-occurrences: ")
          val targetProductID = StdIn.readLine().trim
          if (targetProductID.toUpperCase() == "EXIT") {
            break()
          } else {
            println(filterRecordsToJson(records=records,
                                        productMap = products,
                                        product_id=targetProductID))
          }
        }
      }
    } catch {
      case e: java.io.FileNotFoundException =>
        println(s"Error: File not found at path: $AppConfig.FILENAME_TRANS")
      case e: Exception =>
        println(s"An error occurred while reading the file: ${e.getMessage}")

    }

  }

  def readFileToList(filepath: String): List[String] = {

    try{
      Using.resource(Source.fromFile(filepath)) {
        source => source.getLines().toList
      }
    } catch {
      case e: java.io.FileNotFoundException =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        List.empty[String]
      case e: Exception =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        List.empty[String]
    }
  }

  def loadProductData(filepath: String): Map[String, String] = {
    println(s"\n--- Loading Product Metadata from $filepath ---")
    try{
      Using.resource(Source.fromFile(filepath)) {
        source =>
          val productMap = source.getLines().flatMap{
            line =>
              line.split("\t", 3) match {
                case Array (id, mch, name) => Some((id.trim, name.trim))
                case _ => {
                  println(s"Skipping malformed product line: $line")
                  None
                }
              }
          }.toMap

          println(s"Loaded ${productMap.size} product records")
          productMap
      }
    }catch{
      case e: java.io.FileNotFoundException =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        Map.empty[String, String]
      case e: Exception =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        Map.empty[String, String]
    }

  }

  def parseJsonLine(jsonString: String): Either[Error, Transaction] = {
    // The decode[A] function from io.circe.parser takes the string and the
    // implicit Decoder for type A (which is automatically derived for User).
    decode[Transaction](jsonString)
  }

  def flattenTransaction2: PartialFunction[Any,List[TransDetail]] = {
    case tx: Transaction => tx.itemList.map { item =>
      TransDetail(
        customer = tx.customer,
        date = tx.date,
        store = tx.store,
        item = item.item,
        price = item.price,
        quantity = item.quantity
      )
    }
  }

  def uploadToMySQL(details: List[TransDetail]): Unit={
    println(s"Attempting to upload ${details.size} records to MySQL...")
    try{
      Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
        conn => Using.resource(conn.prepareStatement(AppConfig.INSERT_SQL)) {stmt =>
          details.zipWithIndex.foreach {
            case (detail, index) =>
              stmt.setInt(1, detail.customer)
              stmt.setString(2, detail.date)
              stmt.setString(3, detail.store)
              stmt.setString(4, detail.item)
              stmt.setDouble(5, detail.price)
              stmt.setDouble(6, detail.quantity)

              stmt.addBatch()

              if ((index + 1 % AppConfig.BATCH_SIZE == 0)){
                val results = stmt.executeBatch()
                println(s"Executed batch up to record ${index + 1}. Results: ${results.sum} rows affected.")
              }
          }

          val finalResults = stmt.executeBatch()
          println(s"Final batch executed. Total rows affected in final batch: ${finalResults.sum}.")

        }
      }
      println("Data uploaded to MySQL completed successfully")
    } catch {
      case e: Exception =>
        println(s"CRITICAL DB ERROR: Failed to upload data. Check connection details and database schema.")
        println(s"Error message: ${e.getMessage}")
        throw e
    }

  }

  def generateCoPurchaseFrequency(): Unit={
    println(s"Attempting to generate Co-Purchase-Frequency data...")
    try {
      Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
        conn => Using.resource(conn.createStatement()){ stmt =>
          val affectedRows = stmt.executeUpdate(AppConfig.CPF_SQL)
          println(s"Table 'co_purchased_frequency_scala' updated successfully. (Affected rows: $affectedRows)")
        }
      }
    } catch {
      case e: Exception =>
        println(s"CRITICAL DB ERROR: Failed to upload data. Check connection details and database schema.")
        println(s"Error message: ${e.getMessage}")
        throw e
    }
  }

  def fetchTop5(limit: Int): List[TableRecord] = {
    println("\n--- Fetching Data from table1 into Memory ---")
    val records = mutable.ListBuffer[TableRecord]()
    try {
      limit match {
        case _ if limit > 0 => {
          Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
            conn => Using.resource(conn.prepareStatement(AppConfig.FETCH_TOP5_SQL + " LIMIT ?")) {
              stmt => {
                stmt.setInt(1, limit)
                Using.resource((stmt.executeQuery())) {
                  rs =>
                    while(rs.next()){
                      val record = TableRecord(
                        product_a = rs.getString("item_a"),
                        product_b = rs.getString("item_b"),
                        frequency = rs.getDouble("frequency")
                      )
                      records += record
                    }
                }
              }
            }
          }
        }
        case 0 => {
          Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)){
            conn => Using.resource(conn.createStatement()){
              stmt => Using.resource(stmt.executeQuery(AppConfig.FETCH_TOP5_SQL)){
                rs =>
                  while (rs.next()){
                    val record = TableRecord(
                      product_a = rs.getString("item_a"),
                      product_b = rs.getString("item_b"),
                      frequency = rs.getDouble("frequency")
                    )
                    records += record
                  }
              }
            }
          }
        }
        case _ => None
      }
      println(s"Successfully fetch ${records.size} records from data table")
      records.toList
    } catch {
      case e: Exception =>
        println("ERROR: Failed to fetch data from table. Check the table name and column names.")
        println(s"Error message: ${e.getMessage}")
        List.empty[TableRecord]
    }
  }

  def filterRecordsToJson(records: List[TableRecord], product_id: String, productMap: Map[String, String]): String = {

//    val result = records.filter(item => item.product_a == product_id) // alt
    val filteredRecords = records.filter(_.product_a == product_id)
    if (filteredRecords.isEmpty) {
      return s"[] // No co-occurrence records found for product ID: ${product_id}"
    }

    val recomms = filteredRecords.map {
      record =>
        val pname = productMap.getOrElse(record.product_b, "N/A")
        CoOccurrenceResult(
          product_id = record.product_b,
          product_name = pname,
          frequency = record.frequency
        )
    }
    val result = CoOccurrenceResult_final(
          product_id = product_id,
          product_name = productMap.getOrElse(product_id, "N/A"),
          recommendations = recomms.sortBy(_.frequency).reverse

    )
    result.asJson.spaces2

  }
}
