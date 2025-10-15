package com.sample.arrayDemo

/**
 * ClassName     : listDemo
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-09 11:48 p.m. 
 * @Version : 1.0   
 */
object listDemo {
  def main(args: Array[String]): Unit = {
    val list1 = List(1,2,"AA")
    println(list1)
    val list2 = Nil
    println("list2=" + list2)

    for (i <- list1.indices){
      println(list1(i))
    }
    println("----------------------")
    val list3 =(99 +: 98 +: list1 :+ 4 :+ 5 :+ 6)
    for (i <- list3.indices) {
      println(list3(i))
    }

    println("----------------------")
    val list4 = List(7,8,9) :: (99 +: 98 +: list1 :+ 4 :+ 5 :+ 6)
    println("list4=" + list4)
    for (i <- list4.indices) {
      println(list4(i))
    }

    println("----------------------")
    val list5 = List(7, 8, 9) ::: (99 +: 98 +: list1 :+ 4 :+ 5 :+ 6)
    println("list5=" + list5)
    for (i <- list5.indices) {
      println(list5(i))
    }

  }

}
