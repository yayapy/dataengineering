package com.sample.mapOperations

/**
 * ClassName     : highOrderDef
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 9:34 p.m. 
 * @Version : 1.0   
 */
object highOrderDef {
  def main(args: Array[String]): Unit = {
    val res = test(sum, 2.0)
    print(res)

    test2(printX)
  }

  def test(f: Double => Double, n1: Double) ={
    f(n1)
  }

  def test2(f: () => Unit): Unit = {
    f()
  }

  def sum(d1: Double) : Double ={
    d1 * 2
  }

  def printX(): Unit = {
    println("Hello World!")
  }
}

