package com.sample.matchCase

/**
 * ClassName     : MatchTuple
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 4:28 p.m. 
 * @Version : 1.0   
 */
object MatchTuple {
  def main(args: Array[String]): Unit = {
    val lt = Array[(Int, Int)]((0, 1), (1, 0), (1, 1), (2,3))
    for (obj <- lt){
      val res = obj match {
        case (0, _) => "0...."
        case (y, 0) => "y=" + y
        case (_, 1) => "...1"
        case (x, y) => "x,y=" + x + "," + y
        case _ => "other"
      }
      println("res: " + res)
    }
  }

}
