package com.sample.collectionOperations

/**
 * ClassName     : HighOrderFunc
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 11:06 a.m. 
 * @Version : 1.0   
 */
object HighOrderFunc {
  def main(args: Array[String]): Unit = {
    println(testFunc(f1, 10.3, 20.5))
    testFunc2(f2)
  }

  def testFunc(f:(Double, Double) => Double, d1: Double, d2: Double) = {
    f(d1, d2)
  }

  def f1(d1:Double, d2:Double):Double={
    d1 + d2
  }

  def testFunc2(f: ()=> Unit): Unit={
    f()
  }

  def f2(): Unit = {
    println("Hello HighOrder ~~")
  }

}
