package com.sample.collection

/**
 * ClassName     : TupleDemo
 * Package       : com.sample.collection
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 7:38 p.m. 
 * @Version : 1.0   
 */
object TupleDemo {
  def main(args: Array[String]): Unit = {
    val tuple1 = (1,2,3,"hello")
    println(tuple1)
    println(tuple1._1 + ";" + tuple1._4)

    println(tuple1.productElement(3))
    for (item <- tuple1.productIterator){
      println(item)
    }

  }

}
