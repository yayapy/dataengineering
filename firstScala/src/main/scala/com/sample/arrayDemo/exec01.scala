package com.sample.arrayDemo

import scala.util.Random

/**
 * ClassName     : exec01
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 12:11 a.m. 
 * @Version : 1.0   
 */
object exec01 {
  def main(args: Array[String]): Unit = {
    val res = makeArray(10)
    for (i <- res){
      println(i)
    }
  }

  def makeArray(n: Int): Array[Int] = {
    val a = new Array[Int](n)
    val rand = new Random()
    for (i <- a) yield rand.nextInt(100)

  }

}
