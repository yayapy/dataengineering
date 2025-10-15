package com.sample.matchCase

/**
 * ClassName     : MatchVarPattern
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 4:41 p.m. 
 * @Version : 1.0   
 */
object MatchVarPattern {
  def main(args: Array[String]): Unit = {
    val (x, y) = (10, 20)
    val (q, r) = BigInt(10) /% 3
    val arr = Array(1,7,2,9)
    val Array(first, second, _*) = arr

    println("x,y: " + x + "," + y)
    println("q,r: " + q + "," + r)
    println("first,second: " + first + "," + second)

    val lt = Array[(Int, Int)]((0, 1), (1, 0), (1, 1), (2, 3))
    for (obj <- lt) {
      val res = obj match {
        case (0, _) => "0...."
        case (y, 0) => "y=" + y
        case (_, 1) => "...1"
        case (x, y) => "x,y=" + x + "," + y
        case _ => "other"
      }
      println("res: " + res)
    }

    val map = Map("A" -> 1, "B" -> 0, "C" -> 3)
    for((k, v) <- map){
      println("k,v=" + k + "," + v)
    }
    for ((k, 0) <- map) {
      println("k,v=" + k)
    }
    for ((k, v) <- map if v == 3) {
      println("k,v=" + k + "," + v)
    }
  }

}
