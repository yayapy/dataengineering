package com.sample.collection

import scala.util.Random

/**
 * ClassName     : foldDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 7:32 p.m. 
 * @Version : 1.0   
 */
object foldDemo {
  def main(args: Array[String]): Unit = {
    val list = randList(5)
    println(list)

    println ("--------fold-------")
    println(list.reduce(f))
    println(list.fold(5)(f))
    println(list.foldLeft(5)(f))
    println(list.foldRight(5)(f))
    println ("--------scan-------")
    println(list.scan(5)(f))
    println(list.scanLeft(5)(f))
    println(list.scanRight(5)(f))

    println("--------Char Count--------")
    val sentence = "AAAAAAAAAABBBBBBBDDDDDDCCCCCCCFFFFF"
    println(sentence.foldLeft(Map[Char, Int]())(charCount1))
    println(sentence.scanLeft(Map[Char, Int]())(charCount1))
    println(sentence.foldRight(Map[Char, Int]())(charCount2))




  }

  def charCount1(map: Map[Char, Int], c: Char): Map[Char, Int] = {
    map + (c -> (map.getOrElse(c, 0) + 1))
  }

  def charCount2(c: Char, map: Map[Char, Int]): Map[Char, Int] = {
    map + (c -> (map.getOrElse(c, 0) + 1))
  }

  def randList(n: Int): List[Int] = {
    val rand = new Random()
    val arr = for (i <- 0 until n) yield rand.nextInt(n)

    arr.toList
  }

  def f(n1: Int, n2: Int): Int={
    n1 - n2
  }
}
