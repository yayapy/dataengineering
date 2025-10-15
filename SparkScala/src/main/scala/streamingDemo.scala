import org.apache.spark.SparkConf
import org.apache.spark.streaming.dstream.{DStream, ReceiverInputDStream}
import org.apache.spark.streaming.{Seconds, StreamingContext}

/**
 * ClassName     : streamingDemo
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-28 2:21 p.m. 
 * @Version : 1.0   
 */
object streamingDemo {
  def main(args: Array[String]): Unit={
    // create env object

    val sparkConf = new SparkConf().setMaster("local").setAppName("sstreaming")
    val ssc = new StreamingContext(sparkConf, Seconds(3))

    //listening to port

    val lines: ReceiverInputDStream[String] = ssc.socketTextStream("localhost", 9999)
    val words = lines.flatMap(_.split(" "))
    val wordToOne = words.map((_, 1))
    val wordToCount: DStream[(String, Int)] = wordToOne.reduceByKey(_+_)

    wordToCount.print()
    //close env object

    //startup
    ssc.start()
    ssc.awaitTermination()

  }

}
