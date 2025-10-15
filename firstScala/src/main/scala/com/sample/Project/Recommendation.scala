package com.sample.Project
import scala.io.{Source, StdIn}
import scala.util.Using
import io.circe.parser._
import io.circe.generic.auto._
import io.circe.{Decoder, Error}
import io.circe.syntax._

import java.sql.{Connection, DriverManager, PreparedStatement}
import scala.collection.mutable
import scala.collection.mutable.ListBuffer
import scala.collection.parallel.CollectionConverters._
import scala.util.control.Breaks.{break, breakable}

/**
 * ClassName     : Recommendation
 * Package       : com.sample.Project
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-12 11:57 p.m. 
 * @Version : 1.0   
 */
object Recommendation {
  def main(args: Array[String]): Unit = {
    val dataRaw: List[String] = readFileToList(AppConfig.FILENAME_TRANS)
    val dataJson: List[Either[Error, Transaction]] = dataRaw.map(parseJsonLine)
    val successfulDataJson: List[Transaction] = dataJson.flatMap(_.toOption)
    val transDetails = successfulDataJson.flatMap(flattenTransaction)

    Class.forName(AppConfig.DB_DRIVER)
    uploadTransDetailsToDB(transDetails)
    executeSQL(AppConfig.CPF_SQL)

    val prodDataRaw: List[String] = readFileToList(AppConfig.FILENAME_PRODUCTS)
    val prodMap : Map[String, String] = parseProdLine(prodDataRaw)
    val top5List:List[TableRecord] = fetchTop5()
    println("\n--- Interactive Product Co-occurrence Analysis ---")
    breakable{
      while (true) {
        print("Enter a Product ID (itemA) to find related co-occurrences: ")
        val targetProductID = StdIn.readLine().trim
        if (targetProductID.toUpperCase() == "EXIT"){
          break()
        } else {
          println(getRecommend(top5List, prodMap, targetProductID))
        }
      }
    }

  }

  /**
   * functions
   */
  def readFileToList(filepath: String): List[String] = {
    /*
    read data file from "filepath" data line to a list
     */
    try{
      Using.resource(Source.fromFile(filepath)){
        f => f.getLines().toList
      }

    }catch {
      case e: java.io.FileNotFoundException =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        List.empty[String]
      case e: Exception =>
        println(s"WARNING: Product file not found at path: $filepath. Product names will be 'Name Not Found'.")
        List.empty[String]
    }
  }

  def parseJsonLine(line: String):Either[Error, Transaction]={
    /*
    decode json string
     */
    decode[Transaction](line)
  }

  def flattenTransaction(tx: Transaction): List[TransDetail]={
    /*
    flat transaction to single item lines
     */
    val transItems: ListBuffer[TransDetail] = ListBuffer[TransDetail]()
    for (obj <- tx.itemList){
      transItems +=
      TransDetail(
        customer = tx.customer,
        date = tx.date,
        store = tx.store,
        item = obj.item,
        price = obj.price,
        quantity = obj.quantity
      )
    }
    transItems.toList
  }

  def uploadTransDetailsToDB(td: List[TransDetail]): Unit={
    println(s"Attempting to upload ${td.size} records to MySQL...")
    try{
      Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
        conn => Using.resource(conn.prepareStatement(AppConfig.INSERT_SQL)) {
          stmt => td.zipWithIndex.foreach {
            case (td, index) =>
              stmt.setInt(1, td.customer)
              stmt.setString(2, td.date)
              stmt.setString(3, td.store)
              stmt.setString(4, td.item)
              stmt.setDouble(5, td.price)
              stmt.setDouble(6, td.quantity)

              stmt.addBatch()

              if((index + 1 % AppConfig.BATCH_SIZE == 0)){
                val res = stmt.executeBatch()
                println(s"Executed batch up to record ${index + 1}. Results: ${res.sum} rows affected.")

              }
            }
            val finalResults = stmt.executeBatch()
            println(s"Final batch executed. Total rows affected in final batch: ${finalResults.sum}.")
        }
      }

    }catch{
      case e: Exception =>
        println(s"CRITICAL DB ERROR: Failed to upload data. Check connection details and database schema.")
        println(s"Error message: ${e.getMessage}")
        throw e
    }

  }

  def executeSQL(sql: String): Unit={
    println(s"Attempting to execute SQL...")
    try{
      Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
        conn => Using.resource(conn.createStatement()) {
          stmt =>
            val affectedRows = stmt.executeUpdate(sql)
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

  def parseProdLine(lines: List[String]): Map[String, String]={
    try{
      val prodMap = lines.flatMap {
        line =>
          line.split("\t", 3) match{
            case Array(id, _, name) => Some((id.trim, name.trim))
            case _ => {
              println(s"Skipping malformed product line: $line")
              None
            }
          }
      }.toMap

      println(s"Loaded ${prodMap.size} product records")
      prodMap

    }catch{
      case e: Exception =>
        println(s"WARNING: Invalid Product data")
        Map.empty[String, String]
    }
  }

  def fetchTop5(): List[TableRecord]={
    val records = mutable.ListBuffer[TableRecord]()
    try{
      Using.resource(DriverManager.getConnection(AppConfig.DB_URL, AppConfig.DB_USER, AppConfig.DB_PASS)) {
        conn => Using.resource(conn.createStatement()) {
          stmt =>
            val result = stmt.executeQuery(AppConfig.FETCH_TOP5_SQL)
            while (result.next()) {
              val record = TableRecord(
                product_a = result.getString("item_a"),
                product_b = result.getString("item_b"),
                frequency = result.getDouble("frequency")
              )
              records += record
            }
        }
      }
      records.toList
    }catch{
      case e: Exception =>
        println("ERROR: Failed to fetch data from table. Check the table name and column names.")
        println(s"Error message: ${e.getMessage}")
        List.empty[TableRecord]
    }
  }

  def getRecommend(t5: List[TableRecord], prodMap: Map[String, String], product_id: String): String = {
    val filteredProds : List[TableRecord] = t5.filter(p => p.product_a == product_id)
    if (filteredProds.isEmpty) {
      return s"[] // No co-occurrence records found for product ID: ${product_id}"
    }

    val recomms: List[CoOccurrenceResult] = filteredProds.map{
      p =>
      CoOccurrenceResult(
        product_id = p.product_b,
        product_name = prodMap.getOrElse(p.product_b, "N/A"),
        frequency = p.frequency
      )
    }

    val result = CoOccurrenceResult_final(
      product_id = product_id,
      product_name = prodMap.getOrElse(product_id, "N/A"),
      recommendations = recomms.sortBy(_.frequency).reverse
    )

    result.asJson.spaces2
  }

}
