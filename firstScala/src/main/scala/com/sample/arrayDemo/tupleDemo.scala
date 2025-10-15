package com.sample.arrayDemo

/**
 * ClassName     : tupleDemo
 * Package       : com.sample.arrayDemo
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-09 11:21 p.m. 
 * @Version : 1.0   
 */
object tupleDemo {
  def main(args: Array[String]): Unit = {
    val tuple1 = (1,2,3,"aa",3,4,4,5,6,67,78,8,9,9,0,0,8,8,87,7,7,7)
    println(tuple1)
    println(Tuple22.hashCode())
    println(tuple1._22)
//    for (t <- tuple1){
//      println(t)
//    }
    for (i <- tuple1.productIterator ){

      println(i)
    }
  }

}
