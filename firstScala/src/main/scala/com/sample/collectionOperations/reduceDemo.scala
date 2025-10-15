package com.sample.collectionOperations

import scala.util.Random

/**
 * ClassName     : reduceDemo
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 4:44 p.m. 
 * @Version : 1.0   
 */
object reduceDemo {
  def main(args: Array[String]): Unit = {

//    val list = List("Alice", "Adam", "Bob")
//    println(list.reduce(f))

    val list2 = randList(10)
    println(list2)

    println(list2.reduce(min))

  }

  def f(s1: String, s2: String): String={
//    s1.toUpperCase() + s1.toLowerCase() + ";" + s2.toUpperCase() + s2.toLowerCase()
    s1 + s2
  }

  def min(n1: Int, n2: Int): Int = {
    if (n1 > n2) n2 else n1
  }

  def randList(n: Int): List[Int]={
    val rand = new Random()
    val arr = for(i <-0 until n) yield rand.nextInt(n)

    arr.toList

  }

}
