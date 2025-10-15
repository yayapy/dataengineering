package com.sample.thirdScala
import scala.io.StdIn
import scala.util.control.Breaks._
/**
 * ClassName     : conditionDemo
 * Package       : com.sample.thirdScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 12:19 a.m. 
 * @Version : 1.0   
 */
object conditionDemo {
  def main(args: Array[String]): Unit={
    var age: Short = 0
    breakable(
      while (true) {
        println("Input age:")
        age = StdIn.readShort()
        if (age == 999) {
          break()
        }

        if (age > 25){
          println("Senior")
        } else {
          println("Junior")
        }
      }
    )
    println("loop finished")

//    println("Input year (1000 ~ 2999): ")
//    var year = StdIn.readInt()
//    if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
//      println(s"$year 是闰年")
//    } else {
//      println(s"$year 不是闰年")
//    }
//
//    for (i <- 1 to 10 if i % 2 == 0) {
//      println(i)
//    }
    println("-------------------------------------")
//    for (i <- 1 to 3; j <- i to 3) {
//      println(s"i=$i; j=$j")
//    }
//
//    val res = for (i <- 1 to 5) yield i
//    println(res)
//
//    for (i <- Range(1, 10, 2) ) {
//      println(s"i=$i")
//    }
//
//    val end : Int = 6
//    for (i <- 0 to end) {
//      println(s"$i + " + (end -i) + " = " + end)
//    }
//    println("-------------------------------------")
//    var i: Int = 0
//    while (i < 10) {
//      println("while: " + i)
//      i += 1
//    }
//    println("-------------------------------------")
//    var j: Int = 0
//     do {
//      println("while: " + j)
//      j += 1
//    } while (j < 10)
  }

}
