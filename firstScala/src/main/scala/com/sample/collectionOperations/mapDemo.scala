package com.sample.collectionOperations

/**
 * ClassName     : mapDemo
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 10:50 a.m. 
 * @Version : 1.0   
 */
object mapDemo {
  def main(args: Array[String]): Unit = {
    val list = List(1,3,5,7,9)
//    val list2 = list.map(item => item + 1)
    val list2 = list.map(_ + 1)

    println(list2)
    list.map(item => print(s"$item,"))

  }

}
