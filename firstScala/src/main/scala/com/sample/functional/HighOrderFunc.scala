package com.sample.functional

/**
 * ClassName     : HighOrderFunc
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 8:32 p.m. 
 * @Version : 1.0   
 */
object HighOrderFunc {
  def main(args: Array[String]): Unit = {

  }

  def test(f: (Double, Double) => Double, n1: Double, n2: Double) = {
    f(n1, n2)
  }

  def sum(d1: Double, d2: Double): Double = {
    (d1 + d2)
  }

  val res = test(sum, 10, 30)
  println(res)

}
