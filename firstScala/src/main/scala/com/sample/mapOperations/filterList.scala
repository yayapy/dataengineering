package com.sample.mapOperations

/**
 * ClassName     : filterList
 * Package       : com.sample.mapOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 9:58 p.m. 
 * @Version : 1.0   
 */
object filterList {
  def main(args: Array[String]): Unit = {
    val n1 = List("Alice", "Bob", "Nick")
    val n2 = n1.filter(prefixA)
    println("Name A=" + n2)
  }

  def prefixA(s: String) : Boolean = {
    if (s.toUpperCase.startsWith("A")) true else false
  }
}
