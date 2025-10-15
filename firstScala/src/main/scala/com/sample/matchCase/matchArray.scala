package com.sample.matchCase

/**
 * ClassName     : matchArray
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 2:40 p.m. 
 * @Version : 1.0   
 */
object matchArray {
  def main(args: Array[String]): Unit = {
    val list = List(Array[Int](0), Array[(Int, Int)]((1,0)), Array[(String, Int)](("aa", 1)))

//    var arr = Array[Int](0)
//    println(arr.mkString(","))

    for (obj <- list){
      val result = obj match{
        case Array(0) => "0"
        case Array(0, 1) => "0, 1"
        case Array("aa", 1) => "aa, 1"
        case Array(_*) => "All"
        case Array(x, y) => "x=" + x + "y=" + y
        case _ => "Nothing"
      }
      println(result)
    }


  }

}
