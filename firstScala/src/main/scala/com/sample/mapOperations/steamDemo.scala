package com.sample.mapOperations

/**
 * ClassName     : steamDemo
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 12:47 a.m. 
 * @Version : 1.0   
 */
object steamDemo {
  def main(args: Array[String]): Unit = {

//    def numForm(n: BigInt): LazyList[BigInt] = n #:: numForm(n + 1)
//    val stream1 = numForm(1)
//    for (i <- 0 to 10){
//      println("stream=" + stream1.head + "," + stream1.last)
//    }

    val list = (1 to 100)
    println(list.filter(eq))

    val list1 = (1 to 100)
      .view
      .filter(eq)
    println("view=" + list1)
    println(list1.mkString(";"))

  }
  def eq(n: Int): Boolean={
    n.toString.equals( n.toString.reverse)
  }

}
