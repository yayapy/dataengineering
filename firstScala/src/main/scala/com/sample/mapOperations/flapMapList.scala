package com.sample.mapOperations

/**
 * ClassName     : flapMapList
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 9:54 p.m. 
 * @Version : 1.0   
 */
object flapMapList {
  def main(args: Array[String]): Unit = {
    val n1 = List("Alice", "Bob", "Nick")
    var n3 = List[Char]()
    n3 = n1.flatMap(upperX)
    println("Name Char = " + n3)

    val sentence = "AAAAAAAAAABBBBBBBBBBBBCCCCCCCCCCDDDDDDDDDDD"
//    val ls = sentence.flatMap(upperX)
  }

  def upperX(n: String): String = {
    n.toUpperCase
  }
}
