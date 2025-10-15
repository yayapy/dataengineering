package com.sample.collection

import scala.collection.mutable.ArrayBuffer

/**
 * ClassName     : changeLengthArray
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 3:58 p.m. 
 * @Version : 1.0   
 */
object changeLengthArray {
  def main(args: Array[String]): Unit = {
    val arr01 = ArrayBuffer[Int](1,2)
    println(arr01)
    val arr02 = arr01.appendAll(Array(3, 4,5))
    println(arr02)

    val arr03 = arr02.toArray
    println(arr03.mkString(";"))

  }

}
