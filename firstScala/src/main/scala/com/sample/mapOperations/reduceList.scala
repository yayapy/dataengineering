package com.sample.mapOperations

/**
 * ClassName     : reduceList
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 10:03 p.m. 
 * @Version : 1.0   
 */
object reduceList {
  def main(args: Array[String]): Unit = {
    val l1 = List(1.0,2.0,3.0,4.0,5.0,6.0,7.0,8.0,9.0,10.0)
    val l2 = l1.reduce(sum)
    println("l2=" + l2)

    val l3 = List(3,4,2,7,5)
    val min_val = l3.reduce(less)
    println("min_val=" + min_val)
  }

  def sum(n1:Double, n2: Double): Double = {
    n1 / n2
  }

  def less(n1: Int, n2: Int): Int = {
    if (n1 > n2) n2 else n1
  }
}
