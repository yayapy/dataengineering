package com.sample.functional

/**
 * ClassName     : TypeInfer
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 8:53 p.m. 
 * @Version : 1.0   
 */
object TypeInfer {
  def main(args: Array[String]): Unit = {
    val list = List(1,2,3,4) // infer Int
    println(list.map((x: Int)=> {
      print("exec;")
      x + 1
    }))// use anonymous function
    println(list.map((x)=>x + 1)) //infer Int
    println(list.map(x=>x+1)) // one parameter, no ()
    println(list.map(_ + 1)) // use parameter only once

//    val res = list.reduce(_+_)
  }

}
