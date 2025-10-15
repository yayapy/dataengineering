package com.sample.forthScala

/**
 * ClassName     : execDemo
 * Package       : com.sample.forthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 7:48 p.m. 
 * @Version : 1.0   
 */
object execDemo {
  def main(args: Array[String]): Unit = {
//    printStar(10)
    printPyramids(10)
  }

  def printStar(n: Int): Unit = {
    for (i <-1 to n){
      for (j <-1 to i) {
        print(s"$i * $j = " + (i * j) + "\t")
      }
      println("\r")
    }
  }

  def printPyramids(n1: Int): Unit= {

    for (l <- 1 to n1) {
      println(" " * (n1 - l) + "*" * (l * 2 - 1))
//      println("")
      }
    }
}
