package com.sample.sixthScala

import scala.util.Random

/**
 * ClassName     : reduceOprDemo
 * Package       : com.sample.sixthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 1:00 p.m. 
 * @Version : 1.0   
 */
object reduceOprDemo {
  def main(args: Array[String]): Unit={

//    val list = List(1,2,3,4)
//    var res = list.reduce(sum)
//    println("res=" + res)
//    res = list.reduceLeft(sum)
//    println("res=" + res)
//    res = list.reduceRight(sum)
//    println("res=" + res)

//    val list01 = List(3,4,2,7,5)
    val list01: Array[Int] = makeArray(20)
//    for (item <- list01){
//      println(item + ", ")
//    }
    list01.map(printlist)
    println("")
    println("minv=" + list01.reduce(minValue))
    println("minv_fold=" + list01.fold(5)(minValue))

    val list02: List[Int] = makeRandList(20)
    list02.map(printlist)
    println("")
    println("minv=" + list02.reduce(minValue))
    println("minv_fold=" + list02.fold(5)(minValue))
    println("minus_fold=" + list02.scan(5)(sum))

  }

  def sum(n1: Int, n2: Int): Int={
    n1 - n2
  }

  def minValue(n1:Int, n2: Int): Int={
    if (n1 > n2){
      return n2
    } else {
      return n1
    }
  }

  def printlist(num: Int): Unit={
    print(num + ", ")
  }

  def makeRandList(n1: Int): List[Int]={
    var a: List[Int] = List()
    val rand = new Random()
    for (i <- 0 until n1)
      a = a :+ rand.nextInt(100)
    return a
//    for (i <- a) yield rand.nextInt(100)
  }

  def makeArray(n1: Int): Array[Int] = {
    val a = new Array[Int](n1)
    val rand = new Random()
    for (i <- a) yield rand.nextInt(n1)
  }

}
