package com.sample.mapOperations
import scala.collection.parallel.CollectionConverters._
/**
 * ClassName     : mapList
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 9:29 p.m. 
 * @Version : 1.0   
 */
object mapList {
  def main(args: Array[String]): Unit = {
    val l1 = List[Int](1,3,5)
    var l2 = List[Int]()
//    for (item <-l1) {
//      l2 = l2 :+ item * 2
//    }

//    l2 = l1.map(doubleX).map(doubleX)
//    println("l2=" + l2)

//    val n1 = List("Alice", "Bob", "Nick")
//    var n2 = List[String]()
//    n2 = n1.par.map(upperX).toList
//    println("Name=" + n2)
//    var n3 = List[Char]()
//    n3 = n1.flatMap(upperX)
//    println("Name Char = " + n3)

    val list = List(1,2,3,4,5,6)
    val arr = Array(1,2,3)
    val list2 = list.map(f1)
    println("list2=" + list2.mkString(";"))
    println("Array=" + arr.map(f1).mkString(","))

//    val list3or : List[Tuple3[Int, Int, Int]] = List((1,2,3), (3,4,5), (5,6,7))
//    val list3: List[(Int, Int, Int)] = List((1,2,3), (3,4,5), (5,6,7))
    val list3_ : List[(Int, Int, Int)] = List((1,2,3), (3,4,5), (5,6,7))

    val ff2 = f2 _
    println(ff2((2, 4, 6)))
    val list3 = list3_.par.map(ff2)
    println(list3)


  }

//  def doubleX(n1: Int): Int = {
//    n1 * 2
//  }

  def upperX(n: String): String = {
    n.toUpperCase
  }

  def f1(n: Int): Int = {
    println("f1 revoked")
    n * 2
  }

  def f2(t: (Int, Int, Int)): Int={
    println("data=" + t._1 + ";" + t._2 + ";" + t._3)
    (t._1 + t._2) * t._3
  }


}
