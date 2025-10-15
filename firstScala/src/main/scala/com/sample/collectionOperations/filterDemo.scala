package com.sample.collectionOperations

/**
 * ClassName     : filterDemo
 * Package       : com.sample.collectionOperations
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-14 4:39 p.m. 
 * @Version : 1.0   
 */
object filterDemo {
  def main(args: Array[String]): Unit = {
    val arr = Array("Alice", "Adam", "Bob")

    println(arr.filter(f1).mkString{","})

  }

  def f1(name: String): Boolean={
    name match{
      case _ if (name.startsWith("A")) => true
      case _ => false
    }
  }

}
