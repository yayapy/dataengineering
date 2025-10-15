import org.apache.spark.sql.{Encoder, Encoders, SparkSession, functions}
import org.apache.spark.sql.connector.expressions.aggregate.UserDefinedAggregateFunc
import org.apache.spark.sql.expressions.Aggregator

/**
 * ClassName     : SparkSQLUDAFDemo
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-28 2:28 a.m. 
 * @Version : 1.0   
 */
object SparkSQLUDAFDemo {
  def main(args: Array[String]): Unit={

    val spark = SparkSession.builder().master("local").appName("UDAF").getOrCreate()

    val df = spark.read.json("/Users/xfguo/workspace/spark-warehouse/data/users.json")
    df.createOrReplaceTempView("users")
    spark.sql("select * from users;").show()

    spark.udf.register("ageAvg", functions.udaf(new MyAvgUDAF))
    spark.sql("select ageAvg(age) from users;").show
  }

  /**
   * IN
   * BUF
   * OUT
   */
  case class Buff(var total: Long, var count: Long)

  class MyAvgUDAF extends Aggregator[Long, Buff, Long]{
    // initial value
    override def zero: Buff = {
      Buff(0L, 0L)
    }
    //compute buff
    override def reduce(buff: Buff, in: Long): Buff = {
      buff.total += in
      buff.count += 1
      buff
    }
    //merge buff
    override def merge(b1: Buff, b2: Buff): Buff = {
      b1.total += b2.total
      b1.count += b2.count
      b1
    }
    // computer result
    override def finish(reduction: Buff): Long = {
      reduction.total / reduction.count
    }

    override def bufferEncoder: Encoder[Buff] = {
      Encoders.product
    }

    override def outputEncoder: Encoder[Long] = {
      Encoders.scalaLong
    }
  }

}
