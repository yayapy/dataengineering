package com.sample.secondScala

/**
 * ClassName     : Demo01
 * Package       : com.sample.secondScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-25 9:04 p.m. 
 * @Version : 1.0   
 */
object Demo01 {
  def main(args: Array[String]): Unit = {
//    var c1 = new cat()
//    println(c1)
//    c1 = null
//    println(c1)
    val n1 : Int = 3
    var r1 = scala.math.sqrt(n1)

    println("r1=" + r1)
    var r2 = scala.math.pow(r1, 2)
    println(s"r2=$r2")

    var s1 : String = "Hello"
    println(s1.substring(0, 1))
    println(s1.takeRight(1))

    var r3 : Int = 10 * 3.5.toInt
    println(r3)

    var `_` : Int = 20
    println(s"res=${`_`}")
    println(10 / 3)
    println(-10 % 3)
    println(10 % -3)
    println(-10 % -3)
    println(-10 > -3)
  }

}

class cat{

}