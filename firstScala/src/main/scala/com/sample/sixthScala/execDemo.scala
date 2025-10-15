package com.sample.sixthScala

import scala.collection.mutable.ArrayBuffer

/**
 * ClassName     : execDemo
 * Package       : com.sample.sixthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 1:58 p.m. 
 * @Version : 1.0   
 */
object execDemo {
  def main(args: Array[String]): Unit={
    val sentence = "AAAAAAFFAAABBBBBBEEBBBBCCCCDDCCCCCDDDDDDDDGGDDDD"
//    val arr = ArrayBuffer[Char]()
//    val res01 = sentence.foldLeft(arr)(putArray)
//    println(res01)
//    println("------------------------")
//    val list = List(sentence)
//    println(list)
//    val res02 = list.flatMap(putArray01)
//    println("res02=" + res02)
    println("------------------------")
    val map2 = sentence.foldLeft(Map[Char, Int]())(charCount)
    println(map2)

  }

  def putArray(arr: ArrayBuffer[Char], c: Char): ArrayBuffer[Char]={
    arr.append(c)
    arr
  }

  def putArray01(c: String): String = {
    c
  }

  def charCount(map: Map[Char, Int], c: Char): Map[Char, Int] = {
    map + (c -> (map.getOrElse(c, 0) + 1))
  }

}
