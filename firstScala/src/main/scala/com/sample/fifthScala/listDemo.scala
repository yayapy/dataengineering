package com.sample.fifthScala

/**
 * ClassName     : listDemo
 * Package       : com.sample.fifthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 11:08 p.m. 
 * @Version : 1.0   
 */
object listDemo {
  def main(args: Array[String]): Unit = {
    var list01 = List(1,2,3,4,5)
//    var list02 = Nil

    println(list01)
//    println(list02)
    list01 = 33 +: 44 +: list01 :+ 6 :+ 47
//    val list02 = 0 +: list01

    println(list01)
//    println(list02)

  }


}
