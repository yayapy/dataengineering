package com.sample.parallel
import scala.collection.parallel.CollectionConverters._
/**
 * ClassName     : parallelDemo
 * Package       : com.sample.parallel
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 1:09 a.m. 
 * @Version : 1.0   
 */
object parallelDemo {
  def main(args: Array[String]): Unit = {
    (1 to 5).foreach(print(_))
    println("\n-------------")
    (1 to 10).par.foreach(print(_))
  }

}
