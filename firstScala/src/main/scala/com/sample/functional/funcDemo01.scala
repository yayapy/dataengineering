package com.sample.functional

import scala.:+
import scala.collection.mutable

/**
 * ClassName     : funcDemo01
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 7:14 p.m. 
 * @Version : 1.0   
 */
object funcDemo01 {
  def main(args: Array[String]): Unit = {

    /*
    solution 1 user map
     */
    val list1 = List(1, 2, 3, 4, "abc")
    val list2 = list1.map(f1)
    println("list2=" + list2)
    /*
    solution 1.1 use filter
     */
    val list21 = list1.filter(f2)
    println("list21="+ list21.map(f0))

    /*
    solution 2 use PartiaFunction
     */
    val addOne = new PartialFunction[Any, Int] {
      override def isDefinedAt(x: Any): Boolean = {
//        println("isDefineAt any=" + x)
        if (x.isInstanceOf[Int]) true else false
      }
      override def apply(v1: Any): Int = {
//        println("apply any=" + v1)
        v1.asInstanceOf[Int] + 1
      }
    }

    val list3 = list1.collect(addOne)
    println("list3=" + list3)

    /*
    solution 3 partialFunction + case
     */
    def addOne2: PartialFunction[Any, Int] = {
      case i: Int => i + 1
    }
    println("list3=" + list1.collect(addOne2))
    /*
    solution 4 use case
     */
    println("list4=" + list1.collect{case i: Int => i + 1})


  }

  def f1(i : Any): Any = {
    i match{
      case i: Int => i + 1
      case _ =>
    }
  }

  def f2(i: Any): Boolean = {
    if (i.isInstanceOf[Int]) true else false
  }

  def f0(n: Any):Int={
    n.asInstanceOf[Int] + 1
  }

}
