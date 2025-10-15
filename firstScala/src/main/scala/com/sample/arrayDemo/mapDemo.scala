package com.sample.arrayDemo

import scala.collection.mutable

/**
 * ClassName     : mapDemo
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 1:09 p.m. 
 * @Version : 1.0   
 */
object mapDemo {
  def main(args: Array[String]): Unit = {
    val m = mutable.Map("a"->10, "b"->20, "c"->30)
    println(m)
    for (item <- m) {
      println("Key=" + item._1 + "; Value=" + item._2)
    }

    println(m("b"))
    m("b") = 100
    m("d") = 200
    m += ("e" -> 200, "f" -> 260)
    m += ("a" -> (m.getOrElse("a", 0) + 20))
    println(m("b"))
    val sme = m.getOrElse("a", 999)
    println("sme=" + sme)
    println(m.getOrElse("a", 999))
    println(m.getOrElse("d", 999))
    println(m.getOrElse("e", 999))
    println(m.getOrElse("f", 999))
    m -= ("b", "d")
    println("m=" + m)



  }

}
