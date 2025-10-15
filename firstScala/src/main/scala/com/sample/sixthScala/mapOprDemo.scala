package com.sample.sixthScala

/**
 * ClassName     : mapDemo
 * Package       : com.sample.sixthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 11:18 a.m. 
 * @Version : 1.0   
 */
object mapOprDemo {
  def main(args: Array[String]): Unit = {
    /**
     * iterate list to plus 1 to each item
     */
    val list1 = List(1,3,5,7,9)

//    println(opt01(list1))
//    println(testMapOps(sum,2.3))
//    testMapOps02(myPrinter)
//    testMapOps03(myPrinter01, 111)
//    testMapOps04(myPrinter02, list1)
    val list2 = list1.map(myPrinter01)

  }

  def opt01(ls: List[Int]): List[Int] = {
    /**
     * General solution, use for loop
     */
    var list2 = List[Int]()
    for (item <- ls) {
      list2 = list2 :+ (item + 1)
    }
    return list2
  }

  def testMapOps(f: Double => Double, n1: Double): Double = {
    /**
     * f: Double => Double
     * f: function name
     * 1st Double: function parameter
     * 2nd Double: function return value
     * n1: Double: general parameter
     */
    f(n1)
  }

  def testMapOps02(f:()=>Unit): Unit={
    f()
  }

  def testMapOps03(f: Int => Unit, num: Int): Unit = {
    f(num)
  }

  def testMapOps04(f: List[Int] => Unit, nums: List[Int]): Unit = {
    f(nums)
  }

  def sum(num: Double): Double={
    num * 2
  }

  def myPrinter(): Unit={
    println("Hello World!")
  }

  def myPrinter01(num: Int): Unit={
    println("Number is: " + num * 2)
  }

  def myPrinter02(nums: List[Int]): Unit = {
    for (item <- nums){
      println("Number is: " + item)
    }
  }

}
