package com.sample.forthScala

/**
 * ClassName     : functionDemo
 * Package       : com.sample.forthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 2:42 p.m. 
 * @Version : 1.0   
 */
object functionDemo {
  def main(args: Array[String]): Unit = {
//    var n1:Int = 1
//    var n2:Int = 2
//    var opr:Char = '+'
    var res = cal(23,45,'@')
    if (res == null) {
      println("Error")
    }else {
      println(res)
    }

  }

  def cal(n1: Int, n2: Int, opr: Char): Any = {

//    var res:Int = 0
    if (opr == '+') {
      return n1 + n2
    } else if (opr == '-') {
      return n1 - n2
    } else {
      return null
    }
//    res
  }

}
