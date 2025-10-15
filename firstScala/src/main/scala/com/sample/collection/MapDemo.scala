package com.sample.collection

import scala.collection.mutable

/**
 * ClassName     : MapDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 10:05 p.m. 
 * @Version : 1.0   
 */
object MapDemo {
  def main(args: Array[String]): Unit = {
    val map1 = Map("A" -> 1, "B" -> 2, "C" -> 3)
//    println(map1("A"))
    for((k, v) <- map1) {
      println(s"k=$k, v=$v")
    }

    val map2 = new mutable.HashMap[String, Int]()
    map2("a") = 100
    map2("b") = 200
    println(map2)

    val t1 = ("c", 10)
    val t2 = ("d", 20)
    val t3 = ("e", 30)
    val map3 = Map(t1, t2, t3)
    println(map3.getOrElse("d", 999))
    println(map3.get("c"))
    for (k <- map3.keys){
      print(k + ",")
    }
    print("\n")
    for (v <- map3.values){
      print(v + ",")
    }
    print("\n")
    for (item <- map3) {
      println(s"k=${item._1}, v=${item._2}")
    }
  }
}
