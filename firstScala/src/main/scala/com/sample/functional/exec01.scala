package com.sample.functional

/**
 * ClassName     : exec01
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 9:13 p.m. 
 * @Version : 1.0   
 */
object exec01 {
  def main(args: Array[String]): Unit = {
    val r = swap[Int, String](10, "hello")
    val l = List((10, "hello"), ("OK", 20))

    println("r=" + r)
    println("l=" + l.map(swap))
  }

  def swap[S, T](tup: (S, T)) = {
    tup match {
      case (a :String, b: Int) => (b, a)
      case _ => tup
    }
  }

}
