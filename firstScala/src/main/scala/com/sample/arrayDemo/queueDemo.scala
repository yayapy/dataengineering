package com.sample.arrayDemo

import scala.collection.mutable

/**
 * ClassName     : queueDemo
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-10 11:55 a.m. 
 * @Version : 1.0   
 */
object queueDemo {
  def main(args: Array[String]): Unit = {
    val q1 = new mutable.Queue[Int]
    println("queue=" + q1)

    q1 += 20
    q1 += 30
    q1 ++= List(40, 50, 60)
    println("queue=" + q1)
//    q1.dequeue()
//    println("queue=" + q1)
//    q1.enqueue(1,2,3)
//    println("queue=" + q1)
//    println("head=" + q1.head + "; last=" + q1.last)
//    println("head=" + q1.head + "; tail=" + q1.tail.tail)
//    println("head=" + q1.head + "; tails=" + q1.tails)
    printQue(q1)

//    for (i <- q1.iterator){
//      print(i + ";")
//    }

    def printQue(q: mutable.Queue[Int]): Unit = {
      if (q.length == 1) {
        println(q.head)
      } else{
        println(q.head)
        printQue(q.tail)
      }
//      if (q.length > 1)(
//        printQue(q.tail)
//      )
//      println(q.head)
    }

  }

}
