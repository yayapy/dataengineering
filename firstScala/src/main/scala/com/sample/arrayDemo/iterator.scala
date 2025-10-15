package com.sample.arrayDemo

/**
 * ClassName     : iterator
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 12:37 a.m. 
 * @Version : 1.0   
 */
object iterator {
  def main(args: Array[String]): Unit = {
    val list = List(1,2,3,4,5,6)
    val itr = list.iterator
    while (itr.hasNext) {
      println("list item: " + itr.next())
    }
    println("--------------------")
    for (item <- list.iterator){
      println("list item: " + item)
    }

  }

}
