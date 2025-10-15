package com.sample.collection

/**
 * ClassName     : fixedLengthArray
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 3:50 p.m. 
 * @Version : 1.0   
 */
object fixedLengthArray {
  def main(args: Array[String]): Unit = {
    val arr01 = new Array[Int](4)
    println(arr01.length)
    arr01(3) = 10
    for (i <- arr01){
      println(i)
    }

    val arr02 = Array(1,2,3, "abc")
    arr02(3) = 4
//    arr02(4) = 5 error, fixed length
    arr02.foreach(println)

    val arr03 = arr02.toBuffer
    arr03.appendAll(Array(4,5,6))
    println(arr03)

    val arr34 = Array.ofDim[Int](3,4)
    arr34(1)(2) = 88
    arr34(2)(3) = 99
    for (i <- arr34){
      for (j <- i) {
        print(j + " ")
      }
      println()
    }
  }

}
