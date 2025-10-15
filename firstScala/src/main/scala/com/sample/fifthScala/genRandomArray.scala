package com.sample.fifthScala

import scala.util.Random

/**
 * ClassName     : genRandomArray
 * Package       : com.sample.fifthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 11:48 p.m. 
 * @Version : 1.0   
 */
object genRandomArray {
  def main(args: Array[String]): Unit = {
    val res: Array[Int] = makeArray(10)
    for (item <- res){
      print(item + "; ")
    }
  }

  def makeArray(n1:Int) : Array[Int] = {
    val a = new Array[Int](n1)
    val rand = new Random()
    for (i <- a ) yield rand.nextInt(n1)
  }

}
