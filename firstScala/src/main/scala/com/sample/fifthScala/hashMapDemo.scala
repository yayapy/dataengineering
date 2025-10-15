package com.sample.fifthScala

import scala.collection.mutable

/**
 * ClassName     : hashMapDemo
 * Package       : com.sample.fifthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 12:23 a.m. 
 * @Version : 1.0   
 */
object hashMapDemo {
  def main(args: Array[String]): Unit={
    val map = Map("a1" -> 1, "b1" -> 2,"c1" -> 3)
    println("Map= " + map)

    for (v <- map) {
      println(v._1 + ":" + v._2)
    }
    println("-------------------")
    val map2 = mutable.Map("a" -> 1, "b" -> 2, "c" -> 3)
    map2("a") = 11
    map2("aa") = 88
    map2 += (("dd", 33))
    map2 ++= map
    println("Map2= " + map2)
    println("----------------------")
    println(map2("a"))
    println(map2.get("a"))
    println(map2.getOrElse("aa", 99))
    map2 -= ("c", "c1", "gg")
    println(map2)
    for ((k, v) <- map2){
      println(s"$k: $v")
    }
  }

}
