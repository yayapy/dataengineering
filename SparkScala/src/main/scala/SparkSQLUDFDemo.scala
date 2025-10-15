import org.apache.spark.sql.expressions.Aggregator
import org.apache.spark.sql.{DataFrame, Encoder, Encoders, SparkSession, functions}

import scala.collection.mutable
import scala.collection.mutable.ListBuffer

/**
 * ClassName     : SparkSQLUDFDemo
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-28 2:06 a.m. 
 * @Version : 1.0   
 */
object SparkSQLUDFDemo {
  def main(args: Array[String]): Unit={

    val spark = SparkSession.builder().master("local").appName("SpaqkSQLUDF").getOrCreate()

//    val df: DataFrame = spark.read.json("/Users/xfguo/workspace/spark-warehouse/data/users.json")
//
//    df.createOrReplaceTempView("Users")
//
//    spark.udf.register("prefix", (name:String) => {"User_" + name})
//    spark.udf.register("StdID", (id:Int) => {id + 10000})
//
//    spark.sql("select StdID(age) as id, prefix(username) as username from users;").show

    val df: DataFrame = spark.read
      .format("com.databricks.spark.xml")
      .option("rowTag", "user")
      .option("inferSchema", "true")
      .load("/Users/xfguo/workspace/spark-warehouse/data/users.xml")

    df.write.option("header", "true")
      .mode("overwrite")
      .csv("/Users/xfguo/workspace/spark-warehouse/data/users.csv")

    spark.udf.register("CityRemarkUDAF", functions.udaf(new CityRemarkUDAF))

  }

  /**
   * IN city name
   * BUFF [Total Click, Map[(city, clicks), (city, clicks)]]
   * OUT Memo
   */
  case class Buffer (var total: Long, var citymap:mutable.Map[String, Long])
  class CityRemarkUDAF extends Aggregator[String, Buffer, String] {
    // initial buffer
    override def zero: Buffer = {
      Buffer(0, mutable.Map[String, Long]())
    }
    // update buffer
    override def reduce(buff: Buffer, city: String): Buffer = {
      buff.total += 1
      val newCount: Long = buff.citymap.getOrElse(city, 0L) + 1
      buff.citymap.update(city, newCount)
      buff
    }

    //merge buffer
    override def merge(buff1: Buffer, buff2: Buffer): Buffer = {
      buff1.total += buff2.total

      val map1 = buff1.citymap
      val map2 = buff2.citymap

      //option 1
      map1.foldLeft(map2) {
        case  (map, (city, clicks)) =>{
          val newCount = map.getOrElse(city, 0L) + clicks
          map.update(city, newCount)
          map
        }
      }
      //option 2
      map2.foreach{
        case( city, clicks) =>{
          val newCount: Long = map1.getOrElse(city, 0L) + clicks
          map1.update(city, newCount)
        }
      }
      buff1.citymap = map1
      buff1
    }

    //output result in string
    override def finish(buff: Buffer): String = {
      val remarkList = ListBuffer[String]()
      val totalcnt = buff.total
      val citymap = buff.citymap

      val cityCntList = citymap.toList.sortWith(
        (left, right) => {
          left._2 > right._2
        }
      ).take(2)

      val hasMore = citymap.size > 2
      var rsum = 0L
      cityCntList.foreach{
        case(city, clicks) => {
          val r = clicks * 100 / totalcnt
          remarkList.append(s"${city}:${r} %")
          rsum += r
        }
      }

      if(hasMore) {
        remarkList.append(s"Other:${100 - r}%")
      }

      remarkList.mkString(",")
    }

    override def bufferEncoder: Encoder[Buffer] = Encoders.product

    override def outputEncoder: Encoder[String] = Encoders.STRING
  }
}
