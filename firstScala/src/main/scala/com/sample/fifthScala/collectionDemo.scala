package com.sample.fifthScala

import scala.collection.mutable.ArrayBuffer

/**
 * ClassName     : collectionDemo
 * Package       : com.sample.fifthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 8:31 p.m. 
 * @Version : 1.0   
 */
object collectionDemo {
  def main(args: Array[String]): Unit={
    val arr01 = new Array[Int](3)
    var arr02 = new Array[Int](3)
    var arr_b = new ArrayBuffer[Int]
//
//    arr01(0) = 10
//    arr02(2) = 20

//    println("Array 01: " + arr01.mkString)
//    println("Array 02: " + arr02.mkString)

    for (i <- arr01.indices){
      arr01(i) = i * 12
    }
    for (i <- arr02.indices){
      arr02(i) = i * 16
    }
//    println("------------")
//    arr02 = arr01
//    for (i <- arr02.reverse) {
//      println(i)
//    }
    println("------------")
    for (i <- 1 until 10 ){
      arr_b.append(sum(i))
    }

    arr_b ++= arr01
    arr_b ++= arr02

    for (i <- arr_b){
      print(i + "; ")
    }
    for (i <- arr_b.indices) {
      arr_b(i) += 100
    }
    println("--------------------")
    for (i <- arr_b) {
      print(i + "; ")
    }

  }

  def sum(n1: Int): Int={
    var res: Int = 0
    for (i <- 1 to n1){
      res += i
    }
    return res
  }
}
