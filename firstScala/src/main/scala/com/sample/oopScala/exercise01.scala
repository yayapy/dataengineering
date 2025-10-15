package com.sample.oopScala

/**
 * ClassName     : exercise01
 * Package       : com.sample.oopScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-29 5:45 p.m. 
 * @Version : 1.0   
 */
object exercise01 {
  def main(args: Array[String]): Unit = {

    val s: String = "this is a test"
    println("Option1: " + extractChars(s))

    var list1: List[Long] = List[Long]()
    var r = 1L
    s.foreach {char =>
        list1 = (list1 :+ char.toLong)
        //      r *= _.toLong
    }
    println("Option2: " + list1)

//    println("Option3: " + extractChars_re(s))
    println(mi(3, 6))
    println(mi(3, -5))
    println(mi(2, 0))

  }

  def extractChars(s: String): List[Long]={
    var list: List[Long]  = List[Long]()
    for (item <- s) {
//      print(item.toLong)
      list = list :+ item.toLong
    }
    list
  }
  //
//  def extractChars_re(s: String): List[Long]={
//    var list: List[Long]  = List[Long]()
//
//    if (s.length == 1) {
//      list = list :+ s.charAt(0).toLong
//    } else{
//      list = list + extractChars_re(s.drop(1)).take(1).charAt(0).toLong
//
//    }

//  }

  def mi(x: Double, n: Int): Double = {
    if (n == 0){
      1
    } else if (n > 1){
      x * mi(x, n - 1)
    } else if (n < 1){
      1 / mi(x, -n)
    } else{x}
  }


}

