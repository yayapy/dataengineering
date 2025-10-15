package com.sample.collectionOperations

import scala.io.Source
import scala.util.Using

/**
 * ClassName     : wordCount
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 10:34 p.m. 
 * @Version : 1.0   
 */
object wordCount {
  val FILENAME = "/Users/xfguo/workspace/spark-warehouse/data/words.txt"
  def main(args: Array[String]): Unit = {
    val text = readFile(FILENAME)
    val words = text.flatMap(parseWords).filter(filterNum)
    val mapResult = words.foldLeft(Map[String, Int]())(wc)

//    mapResult.toList.sortBy(_._2).reverse.foreach(println)

    val maxCount = mapResult.reduce(mostFreqWord)._2
    println("Most used words: \n" +mapResult.filter(t => t._2 == maxCount).toList)
    val minCount = mapResult.reduce(leastFreqWord)._2
    println("Least used words: \n" + mapResult.filter(t => t._2 == minCount).toList)

  }

  def readFile(filepath: String): List[String]= {
    try{
      Using.resource(Source.fromFile(filepath)){
        f => f.getLines().toList
      }
    }
    catch{
      case e: Exception =>
        println(s"Read file error: ${e.getMessage}")
        List.empty[String]
    }
  }

  def parseWords(s: String): List[String] = {
    s.split("[\\s\\p{Punct}]+").toList
  }

  def filterNum(word: Any): Boolean ={
    word match {
      case _ if (word.asInstanceOf[String].matches("^-?\\d+(\\.\\d+)?$")) => false
      case _ => true
    }
  }

  def wc(map: Map[String, Int], s: String): Map[String, Int]={
    map + (s -> ( map.getOrElse(s, 0) + 1))
  }

  def mostFreqWord(t1: (String, Int), t2: (String, Int)): (String, Int) = {
    if (t1._2 > t2._2) t1 else t2
  }

  def leastFreqWord(t1: (String, Int), t2: (String, Int)): (String, Int) = {
    if (t1._2 < t2._2) t1 else t2
  }
}
