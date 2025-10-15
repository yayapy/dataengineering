
import org.apache.spark.rdd.RDD
import org.apache.spark.{SparkConf, SparkContext}

/**
 * ClassName     : wordCount
 * Package       : 
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 11:20 p.m. 
 * @Version : 1.0   
 */
object wordCount {
  def main(args: Array[String]): Unit={
    val sparkConf = new SparkConf().setMaster("local").setAppName("wordCount")
    val sc = new SparkContext(sparkConf)

    //read lines from file
    val lines: RDD[String] = sc.textFile("/Users/xfguo/workspace/spark-warehouse/data/word_count.txt")


    //split sentence to words
    val words : RDD[String] = lines.flatMap(_.split(" "))

    //group words to count
    val wordGroup: RDD[(String, Iterable[String])] = words.groupBy(word=>word)

    val arr: Array[(String, Iterable[String])] = wordGroup.collect()
    arr.foreach(println)

//    //transfer to {word: count}
//    val wordToCount = wordGroup.map{
//      case (word, list) => {
//        (word, list.size)
//      }
//    }
//    //print out result
//    val arr: Array[(String, Int)] = wordToCount.collect()
//    arr.foreach(println)

    sc.stop()
  }

}
