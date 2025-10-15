package com.sample.matchCase

/**
 * ClassName     : MidExpress
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 7:03 p.m. 
 * @Version : 1.0   
 */
object MidExpress {
  def main(args: Array[String]): Unit = {
    List(1,2,3,5,7,9) match{
      case first::second::rest => print(first+second+rest.length)
      case _ => println("Not Match")
    }

  }

}
