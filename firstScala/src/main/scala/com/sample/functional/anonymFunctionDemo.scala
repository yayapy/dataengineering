package com.sample.functional

/**
 * ClassName     : anonymFunctionDemo
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 8:23 p.m. 
 * @Version : 1.0   
 */
object anonymFunctionDemo {
  def main(args: Array[String]): Unit = {
    /*
    anonymous function
    1. no name
    2, don't assign return type

     */
    val triple = (x: Int) => {
      x match {
        case _ if x < 10 => x * 3
        case _ => 30
      }
    }
    println(triple(7))

    println("List=" + List(1,3,5,8,34,12,4,7,23).map(triple))
  }
}
