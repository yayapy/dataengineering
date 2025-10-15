package com.sample.fifthScala

/**
 * ClassName     : execDemo
 * Package       : com.sample.fifthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-27 12:00 a.m. 
 * @Version : 1.0   
 */
object execDemo {
  def main(args: Array[String]): Unit={
    val arr01 = Array(1,2,3,4,5,6,7,8,9,10)

    for(i <- arr01.indices by 2){
      val t = arr01(i)
      arr01(i) = arr01(i + 1)
      arr01(i + 1 ) = t
    }

    for (item <- arr01) {
      print(item + "; ")
    }
  }

}
