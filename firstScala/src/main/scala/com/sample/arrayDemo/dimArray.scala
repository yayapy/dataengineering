package com.sample.arrayDemo

/**
 * ClassName     : dimArray
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-09 10:53 p.m. 
 * @Version : 1.0   
 */
object dimArray {
  def main(args: Array[String]): Unit = {
    val arr = Array.ofDim[Int](3,4)
    arr(1)(2) = 88
    arr(2)(1) = 99
    for (i <- arr) {
      for (j <- i) {
        print(j + " ")
      }
      print("\n")
    }
  }

}
