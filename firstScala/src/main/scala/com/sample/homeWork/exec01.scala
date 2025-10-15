package com.sample.homeWork

import scala.beans.BeanProperty

/**
 * ClassName     : exec01
 * Package       : com.sample.homeWork
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-08 8:40 p.m. 
 * @Version : 1.0   
 */
object exec01 {
  def main(args: Array[String]): Unit = {
//    val t1 = new timeX(5, 23)
//    val t2 = new timeX(5,11)
//    println(t1.before(t2))
//    val t3 = new timeX(5,11)
//    println(t3.before(new timeX(6, 45)))
//
//    var st = new Student("Mike", 101)
//    st.printStudent()
//    st.setName("Tom")
//    st.setId(100)
//    st.printStudent()

    val t5 = new timeX2()
    t5.setHours(23)
    t5.setMinutes(45)
    t5.printTime()

  }

}

class timeX(inHours: Int, inMin: Int){
  val hours: Int = inHours
  val minutes: Int = inMin

  def before(other: timeX): Boolean = {
    if (this.hours < other.hours){
      return true
    }else if (this.hours > other.hours){
      return false
    }else{
      if (this.minutes < other.minutes) {
        return true
      }else {
        return false
      }
    }
  }
}


class Student() {
  @BeanProperty
  var name: String = _
  @BeanProperty
  var id: Int = _

  def this(inName: String, inID: Int){
    this()
    this.name = inName
    this.id = inID
  }

  def printStudent(): Unit={
    println("ID: " + this.id + "; Name:" + this.name )
  }
}

class timeX2(){
//  @BeanProperty
  private var hours: Int = _
//  @BeanProperty
  private var minutes: Int = _

  def setHours(inHour: Int): Unit = {
    if (inHour < 0 | inHour > 24) {
      println("ERROR: hours value is 0 to 24")
    }else{
      this.hours = inHour
    }
  }

  def setMinutes(inMin: Int): Unit = {
    if (inMin < 0 | inMin > 60) {
      println("ERROR: hours value is 0 to 60")
    } else {
      this.minutes = inMin
    }
  }

  def before(other: timeX): Boolean = {
    if (this.hours < other.hours){
      return true
    }else if (this.hours > other.hours){
      return false
    }else{
      if (this.minutes < other.minutes) {
        return true
      }else {
        return false
      }
    }
  }

  def printTime(): Unit={
    println("Time is: " + this.hours + ":" + this.minutes)
  }
}