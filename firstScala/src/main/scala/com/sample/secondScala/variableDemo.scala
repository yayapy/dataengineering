package com.sample.secondScala

/**
 * ClassName     : variableDemo
 * Package       : com.sample.secondScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-25 5:37 p.m. 
 * @Version : 1.0   
 */
object variableDemo {
  def main(args: Array[String]): Unit = {
    var sal: Double = 1.1
    var name: String = "Scott"
    var age: Int = 33

//    println("sal = " + sal +" name = " + name + " age = " + age)
    var arr = new Array[String](3)
    arr(0) = sal.toString
    arr(1) = name
    arr(2) = age.toString

    var arr01 = Array("5000", "Tom", "45")
    printProfile(arr01)
  }

  def printProfile(args: Array[String]): Unit = {
    println("Print Profile:")
    println("sal = " + args(0) +" name = " + args(1) + " age = " + args(2))
  }
}
