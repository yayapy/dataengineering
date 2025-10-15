package com.sample.collection

import scala.collection.mutable

/**
 * ClassName     : QueueDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 9:43 p.m. 
 * @Version : 1.0   
 */
object QueueDemo {
  def main(args: Array[String]): Unit = {
    val q1 = new mutable.Queue[Int]
//    val q1 = new mutable.Queue[Int]
    q1 += 20 += 30
    q1 ++= List(40, 50, 60)
    println("queue=" + q1)
    for(i <- q1.indices) {
      print(q1.head + "::" + q1.tail + "::" + q1.last + ";")
      q1.dequeue()
      println(q1)
//      q1.enqueue(i * 100)
    }
  }
}
