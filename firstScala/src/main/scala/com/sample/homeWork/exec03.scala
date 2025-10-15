package com.sample.homeWork

/**
 * ClassName     : exec03
 * Package       : com.sample.homeWork
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-08 10:43 p.m. 
 * @Version : 1.0   
 */
object exec03 {
  def main(args: Array[String]): Unit = {
    val b = new B
    println(b.n1)
    b.test01()
    b.sayHello()

  }

}

class A{
  var n1: Int = 100
  protected var n2: Int = 200
  private var n3: Int = 300

  def test01(): Unit = {
    println("A test 01")
  }

  protected def test02(): Unit = {
    println("A test 02")
  }

  private def test03(): Unit = {
    println("A test 03")
  }
}

class B extends A {
  def sayHello(): Unit ={
    println("sayHello~~ " + this.n1)
    println("sayHello~~ " + this.n2)

    this.test01()
    this.test02()

  }

  override def test01(): Unit = {
    super.test01()
    println("B test 01")
  }
}