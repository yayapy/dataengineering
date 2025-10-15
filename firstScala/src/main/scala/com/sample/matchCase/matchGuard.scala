package com.sample.matchCase

/**
 * ClassName     : matchGuard
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 1:33 p.m. 
 * @Version : 1.0   
 */
object matchGuard {
  def main(args: Array[String]): Unit = {
    for (ch <- "+-3!4") {
      var sign = 0
      var digit = 0
      ch match {
        case '+' => sign = 1
        case '-' => sign = -1
        case _ if ch.toString.equals("3") => digit = 3
        case _ if ch.toInt > 4 => println("Greater than 4")
        case _ => sign = 2
      }
      println(ch + " " + sign + " " + digit)
    }
  }
}
