package com.sample.sixthScala

/**
 * ClassName     : mapSetOpsDemo
 * Package       : com.sample.sixthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 11:56 a.m. 
 * @Version : 1.0   
 */
object mapSetOpsDemo {
  def main(args: Array[String]): Unit={
    val list1 = List(1,3,5,7,9)
    val list2 = list1.map(mul)
    println("list2=" + list2)

    val listn = List("sky","land","sea")
    val listn01 = listn.map(upperCase)
    println("listn01=" + listn01)
    val listn02 = listn.flatMap(upperCase)
    println("listn02=" + listn02)
    val list03 = listn.filter(filterByCapital)
    println("list03=" + list03)
  }


  def mul(n: Int): Int={
    val res = n * 2
    println("res=" + res)

    return res
  }

  def upperCase(name: String): String={
    return name.toUpperCase()
  }

  def filterByCapital(word: String): Boolean={
//    word.startsWith("S") || word.startsWith("s")
    word.toUpperCase.startsWith("S")
  }
}
