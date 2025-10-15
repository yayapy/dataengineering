package com.sample.matchCase

/**
 * ClassName     : matchDemo
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 1:15 p.m. 
 * @Version : 1.0   
 */
object matchDemo {
  def main(args: Array[String]): Unit = {
    val n1 = 10
    val n2 = 20
    var res = 0
    val operator = '/'

    operator match {
      case '+' => {
        res = n1 + n2
        print("res=" + res)
      }
      case '-' => {
        res = n1 - n2
        print("res=" + res)
      }
      case '*' => {
        res = n1 * n2
        print("res=" + res)
      }
      case _ => println("wrong operator")
    }

  }

}
