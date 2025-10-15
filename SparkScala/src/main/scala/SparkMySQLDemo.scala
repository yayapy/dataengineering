import org.apache.spark.sql.{DataFrame, SparkSession}

/**
 * ClassName     : SparkMySQLDemo
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-28 11:55 a.m. 
 * @Version : 1.0   
 */
object SparkMySQLDemo {
  def main(args: Array[String]): Unit={
    val spark = SparkSession.builder().master("local").appName("connMySQL").getOrCreate()

//    val jdbcUrl = s"jdbc:mysql://192.168.5.48:3306/stock_data_db"
//    val jdbcOprions = Map(
//      "url" -> jdbcUrl,
//      "dbtable" -> "daily_stock_prices",
//      "user" -> "delab",
//      "password" -> "abc123456",
//      "driver" -> "com.mysql.cj.jdbc.Driver"
//    )
//    val df : DataFrame = spark.read
//      .format("jdbc")
//      .options(jdbcOprions)
//      .load()
//
//
//    df.createOrReplaceTempView("stocks")
//    val df_TTO : DataFrame = spark.sql("select * from stocks where ticker = 'T.TO';")
//    df_TTO.show
//    df_TTO.write.csv("/Users/xfguo/workspace/spark-warehouse/data/T-TO.csv")

    val jdbcUrl02: String = "jdbc:mysql://192.168.5.48:3306/master"
    val jdbcOptions: Map[String, String] = Map(
      "url" -> jdbcUrl02,
      "dbtable" -> "biopic",
      "user" -> "delab",
      "password" -> "abc123456",
      "driver" -> "com.mysql.cj.jdbc.Driver"
    )

    val df : DataFrame = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .csv("/Users/xfguo/workspace/spark-warehouse/data/biopics_*.csv")

    df.show

    df.write.format("jdbc")
      .options(jdbcOptions)
      .mode("overwrite")
      .save()

  }

}
