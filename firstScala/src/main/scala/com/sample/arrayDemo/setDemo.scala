package com.sample.arrayDemo

import scala.collection.mutable

/**
 * ClassName     : serDemo
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 2:04 p.m. 
 * @Version : 1.0   
 */
object setDemo {
  def main(args: Array[String]): Unit = {
    val s = Set(1,2,3,4,5)
    val ss = mutable.Set(1,2,3,4,5)
//    s += 6
    ss += 6
    ss -= 3
    ss -= 100
    for (i <- ss){
      print(i + "; ")
    }
    println()
    println(ss.take(1))

  }

}
