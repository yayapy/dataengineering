package com.sample.sixthScala

/**
 * ClassName     : zipDemo
 * Package       : com.sample.sixthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 2:27 p.m. 
 * @Version : 1.0   
 */
object zipDemo {
  def main(args: Array[String]): Unit={
    val list1 = List(1,3,5)
    val list2 = List(2,4,6, 8)
    val list3 = List('a','b','c', 'd')

    val res = list3.zip(list1.zip(list2))
    println(res)
//    val res = list3.map(printList)

  }

  def printList(item: Int): Unit={
    print(item + ", ")
  }
}
