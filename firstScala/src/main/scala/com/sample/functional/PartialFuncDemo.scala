package com.sample.functional

/**
 * ClassName     : PartialFuncDemo
 * Package       : com.sample.functional
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 11:15 a.m. 
 * @Version : 1.0   
 */
object PartialFuncDemo {
  def main(args: Array[String]): Unit = {
    val list = List(1,2,3, 100, "abc")
    val list2 = list.filter { obj => {
          obj match {
            case i: Int => true
            case _ => false
          }
      }
    }

    println("list2=" + list2.map(f1))

    val list3 = list.collect(f3)
    list3.foreach(println)
  }

  def f1(n: Any): Int={
    // Not valid in this case
    val num = n.asInstanceOf[Int]
    if (num < 100) num + 1
    else num
  }

  def f2(n: Any): Any={
    // Not valid in this case
    n match{
      case i: Int => i + 1
      case _ =>
    }
  }

  val f3 = new PartialFunction[Any, Int] {
    override def isDefinedAt(x: Any): Boolean = if (x.isInstanceOf[Int]) true else false
    override def apply(v1: Any): Int = v1.asInstanceOf[Int] + 1
  }
}
