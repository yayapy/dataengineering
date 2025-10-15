import org.apache.spark.rdd.RDD
import org.apache.spark.sql.{DataFrame, Dataset, SparkSession}

/**
 * ClassName     : SparkSQLDemo01
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-28 12:41 a.m. 
 * @Version : 1.0   
 */
object SparkSQLDemo01 {
  def main(args: Array[String]): Unit={
    val spark = SparkSession.builder().appName("SparkSQL").master("local").getOrCreate()
    import spark.implicits._

//    val df_users = spark.read.option("inferSchema", "true").json("/Users/xfguo/workspace/spark-warehouse/data/users.json")
//    val ds_users :Dataset[Person] = df_users.as[Person]
//
//    ds_users.show
//    ds_users.printSchema()
//
    val locations = List(Location("Toronto", "ON"), Location("Quobec", "QC"))
    val ds_loc: Dataset[Location] = locations.toDS()

    val rdd : RDD[(Int, String, String)] = spark.sparkContext
      .makeRDD(List((6, "Toronto", "ON"), (10, "Quobec", "QC")))

    println(rdd.collect().mkString("Array(", ", ", ")"))
    val df_city: DataFrame = rdd.toDF("id", "city", "province")
    df_city.show()

    df_city.select("city").show
    df_city.select("province").show
    df_city.filter("id > 8").show


//    ds_loc.write.option("header", "true").mode("overwrite").csv("/Users/xfguo/workspace/spark-warehouse/data/locations.csv")
//
//    ds_loc.show()
//    ds_loc.printSchema(1)

//    val df = spark.read.option("header", "true").option("inferSchema", "true").csv("/Users/xfguo/workspace/pysandbox/data/biopics.csv")
//
//    //SQL
//    df.createOrReplaceTempView("biopic")
//    val df_can: DataFrame = spark.sql("select * from biopic where country = 'Canada';")
//    val df_otr: DataFrame = spark.sql("select * from biopic where country != 'Canada';")
//
//    df_can.write.option("header", "true").mode("overwrite").csv("/Users/xfguo/workspace/spark-warehouse/data/biopics_Canada.csv")
//    df_otr.write.option("header", "true").mode("overwrite").csv("/Users/xfguo/workspace/spark-warehouse/data/biopics_Other.csv")

//    val df = spark.read.option("header", "true").option("inferSchema", "true").csv("/Users/xfguo/workspace/spark-warehouse/data/biopics_*.csv")
//
//    df.createOrReplaceTempView("biopic")
//    spark.sql("select count(1) from biopic;").show
    //DSL


    //close and exit
    spark.close()
  }

  case class Location(city: String, province: String)
  case class Person(age: BigInt, username:String)


}
