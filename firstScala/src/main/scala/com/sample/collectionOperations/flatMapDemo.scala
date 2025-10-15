package com.sample.collectionOperations

/**
 * ClassName     : flatMapDemo
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 11:27 a.m. 
 * @Version : 1.0   
 */
object flatMapDemo {
  def main(args: Array[String]): Unit={
    val list = List(List(1,2,3), List(4,5,6), Array(7,8,9))

    list.foreach(println)
    println("------------")
    val list2 = list.flatMap(flatList)
    print(list2)

  }

  def flatList(col: Any): List[Int]={
    col match{
      case col: List[Int] => col
      case col: Array[Int] => col.toList
    }
  }

}
