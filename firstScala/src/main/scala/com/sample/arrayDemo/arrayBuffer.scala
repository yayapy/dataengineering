package com.sample.arrayDemo

import scala.collection.mutable.ArrayBuffer

/**
 * ClassName     : arrayBuffer
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-09 10:17 p.m. 
 * @Version : 1.0   
 */
object arrayBuffer {
  def main(args: Array[String]): Unit = {
    val arr01 = ArrayBuffer[Any](3,2,5, "e")
    println(arr01.hashCode())
    arr01.appendAll(Array[Any](4,6,7))
    println(arr01.hashCode())
    for (i <- arr01){
      println("i = " + i)
    }

    val arr02 = new Array[Double](4)
    val arr03 = arr02.toBuffer
    arr03.appendAll(Array[Double](3))
    for(i <- 0 to 4){
      arr03(i) = i * 2 / 3
      println("n = " + arr03(i))
    }

  }
}
