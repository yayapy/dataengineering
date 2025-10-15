package com.sample.collection

/**
 * ClassName     : ListDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 8:04 p.m. 
 * @Version : 1.0   
 */
object ListDemo {
  def main(args: Array[String]): Unit = {
    val list1: List[Int] = List(1,2,3)

    val list2 = Nil
    val list3 = list2 :+ 1
    val list4 = list1 :: list3
    val list5 = list1 ::: list3 ::: Nil
//    val list6 = list1 + list3
    println("list1=" + list1)
    println("list2=" + list2)
    println("list3=" + list3)
    println("list4=" + list4)
    println("list5=" + list5)
  }

}
