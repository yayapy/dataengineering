package com.sample.collection

import scala.util.Random

/**
 * ClassName     : exec01
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 8:30 p.m. 
 * @Version : 1.0   
 */
object exec01 {
  def main(args: Array[String]): Unit = {
    println(randArray(10).mkString(","))
    println("-----------------")
    println(randArray2(10).mkString(","))
    println("-----------------")
    println(swap(Array(1,2,3)))

  }

  def randArray(n: Int): Array[Int]={

    val arr = new Array[Int](n)
    for (i <- arr.indices) {
      val rand = new Random()
      arr(i) = rand.nextInt(n)
    }

    arr
  }

  def randArray2(n: Int): Array[Int]={
    val rand = new Random()
    val arr = for (i <- 0 until n) yield rand.nextInt( n * 10 )
    arr.toArray
  }

  def swap(list: Array[Int]): List[Int]={
    for (i <- 0 until list.length - 1){
      list(i) += list(i + 1)
      list(i+1) = list(i) - list(i + 1)
      list(i) -= list(i+1)
    }
    list.toList
  }

}
