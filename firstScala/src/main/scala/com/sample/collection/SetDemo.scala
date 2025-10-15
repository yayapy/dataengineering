package com.sample.collection

/**
 * ClassName     : SetDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 10:56 p.m. 
 * @Version : 1.0   
 */
object SetDemo {
  def main(args: Array[String]): Unit = {
    import scala.collection.mutable

    val set01 = Set(1,2,3,4)
    val set02 = mutable.Set(1,2,3,4)

    println("set01=" + set01)
    println("set02=" + set02)

//    set01 += 5
    println(set02.hashCode())
    set02 += 3
    println(set02.hashCode())
    val set03 = set02.+(5)
    println("set02=" + set02)
    println("set03=" + set03)

    set02.remove(1)
    set02 -= 2
    println("set02=" + set02)

  }
}
