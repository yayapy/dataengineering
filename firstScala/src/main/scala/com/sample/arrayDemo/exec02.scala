package com.sample.arrayDemo

/**
 * ClassName     : exec02
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 12:20 a.m. 
 * @Version : 1.0   
 */
object exec02 {
  def main(args: Array[String]): Unit = {
    val arr = Array(1,2,3,4,5)
    println(arr.toBuffer)
    println("--------------------")
    switch01(arr)
    println("--------------------")
    switch02(arr)
  }

  def switch01(arr: Array[Int]): Unit = {
    for (i <- arr.indices by 2) {
      if (i < arr.length - 1) {
        arr(i) += arr(i + 1)
        arr(i + 1) = arr(i) - arr(i + 1)
        arr(i) -= arr(i + 1)
      }
    }
    println(arr.toBuffer)
  }

  def switch02(arr: Array[Int]): Unit = {
    for (n <- arr.indices ) {
      for (i <- arr.indices) {
        if (i < arr.length - 1) {
          if (arr(i) < arr(i + 1)) {
            arr(i) += arr(i + 1)
            arr(i + 1) = arr(i) - arr(i + 1)
            arr(i) -= arr(i + 1)
          }
        }
      }
    }
    println(arr.toBuffer)
  }

}
