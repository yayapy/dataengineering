package com.sample.oopScala

import scala.beans.BeanProperty

/**
 * ClassName     : oopDemo
 * Package       : com.sample.oopScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-29 4:08 p.m. 
 * @Version : 1.0   
 */
object oopDemo {
  def main(args: Array[String]): Unit = {
//    var cat1 :Cat = new Cat()
//    cat1.name = "Tom"
//    cat1.age = 2
//    cat1.color = "white"
//
//    println(cat1.sum(174, 367))
//    println(cat1.boss)
//    var t1 : Tiger = new Tiger()
//    t1.name = "tigger"
//    t1.loctype = "NorthEastern"

//    val s = "This is a test"
//    println(s.isInstanceOf[Char])

    val px = new PersonX("Tom", 'M', 34)
    px.printPerson()

    val p = new Person(334)
    p.setGender('F')
    p.printPerson()

  }
}

class Cat {
  var name: String = ""
  var age: Int = 0
  var color : String = "White"
  var boss : Person = _

  def sum(n1: Int, n2: Int): Int = {
    n1 + n2
  }
}

class Tiger extends Cat{
  var loctype: String = "Tigger"
}

class Person {
  var name : String = _
  @BeanProperty
  var gender : Char = _
  var age : Int = _

  def this(inName: String) {
    this()
    this.name = inName
  }
  def this(inAge: Int) {
    this("Mike")
    this.age = inAge
  }

  def printPerson(): Unit = {
    println("name=" + this.name + "; Gender=" + this.gender + "; Age=" + this.age)
  }

}

class PersonX(inName: String, inGender: Char, inAge: Int) {
  var name : String = inName
  var gender : Char = inGender
  var age : Int = inAge
  println("Hello " + this.name)
  def printPerson(): Unit = {
    println("name=" + this.name + "; Gender=" + this.gender + "; Age=" + this.age)
  }
}
