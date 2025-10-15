package com.sample.secondScala

/**
 * ClassName     : dataTypeDemo
 * Package       : com.sample.secondScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-25 7:51 p.m. 
 * @Version : 1.0   
 */
object dataTypeDemo {
  def main(args: Array[String]): Unit = {
    var n1:Int = 1
    var c1: Char = '我'
    var c2: Char = 25106
    println("n1="+n1.toString)
    println("c1=" + c1.toInt)
    println("c1=" + c2 )

    var n3 = 9.223372036854776e18
    var n4:Double = 9.223372036854776e18

    println(n3)
    println(n4)

    var isPass: Boolean = false
    var isPass2 = true

    val res = sayOK()
    println(res)

    val t = null
    println(t)
    val t2 = test()
  }

  def sayOK(): String = {
    println("sayOK~~")

    return "Good!"
  }

  def test(): Nothing = {
    throw new Exception()
  }
}
