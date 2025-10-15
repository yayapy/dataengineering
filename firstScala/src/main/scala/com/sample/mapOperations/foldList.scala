package com.sample.mapOperations

import scala.collection.mutable.ArrayBuffer

/**
 * ClassName     : foldList
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 10:30 p.m. 
 * @Version : 1.0   
 */
object foldList {
  def main(args: Array[String]): Unit = {
//    val l1 = List(1,2,3,4)
//    val l2 = l1.fold(5)(minus)
//    println("l2=" + l2)
//    val l3 = l1.foldLeft(5)(minus)
//    println("l3=" + l3)
//    val l4 = l1.foldRight(5)(minus)
//    println("l4=" + l4)
//    val l5 = l1.scan(5)(minus)
//    println("l5=" + l5)
//    println("l5=" + l1.scanLeft(5)(minus))
//    println("l5=" + l1.scanRight(5)(minus))

    val ls = (1 to 10).scan(0)(sum)
    println("ls=" + ls)

    val sentence = "AAAAAAAAAABBBBBBBBBBBBCCCCCCCCCCDDDDDDDDDDD"
    val arr = ArrayBuffer[Char]()
    println("Chars=" + sentence.foldLeft(arr)(putArray))

//    val list = List(sentence)
    val res = sentence.flatMap(outputChar)
    println("Chars=" + res)
    println("String list=" + sentence.toList)



//    val map2 = sentence.foldLeft(Map[Char, Int]())(charCount)
//    println(map2)

  }

  def charCount(mmp: Map[Char, Int], c: Char): Map[Char, Int]= {
    mmp + (c -> (mmp.getOrElse(c, 0) + 1))
//    mmp(c) = mmp.getOrElse(c, 0) + 1
//    mmp
  }

  def minus(n1:Int, n2: Int) : Int={
    n1 - n2
  }

  def sum(n1:Int, n2: Int): Int = {
    n1 + n2
  }

  def putArray(arr: ArrayBuffer[Char], c:Char): ArrayBuffer[Char]={
    arr.append(c)
    arr
  }

  def outputChar(c: Char): String={
    c.toString
  }



}
