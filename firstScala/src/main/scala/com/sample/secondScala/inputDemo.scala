package com.sample.secondScala

import scala.io.StdIn
/**
 * ClassName     : inputDemo
 * Package       : com.sample.secondScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 12:04 a.m. 
 * @Version : 1.0   
 */
object inputDemo {
  def main(args: Array[String]): Unit={
    var name = StdIn.readLine("Input name:")
    println(s"Name=$name")
    println("Input age:")
    var age = StdIn.readShort()
    println(s"Age=$age")
  }

}
