package com.sample.oopScala

/**
 * ClassName     : ClassandObject
 * Package       : com.sample.oopScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-08 9:45 a.m. 
 * @Version : 1.0   
 */
object ClassandObject {
  def main(args: Array[String]): Unit = {
//    val e = new Employee()
//    println("e.sal=" + e.sal)
//    e.sal += 100
//    println("e.sal=" + e.sal)
//
//    println(e)
//    println(e.hashCode() )
//    val m = new MethodExec()
//    m.print10by8()
//    m.len = 3.45f
//    m.wid = 4.67f
//    println(m.printArea())
    val cube1 = new CubeX()
    cube1.len = 12.34f
    cube1.wid = 23.74f
    cube1.hig = 5.68f

    cube1.printVolumn()

  }

}

class Employee{
  var id: Int = 10
  var name: String = "Tom"
  var sal: Double = 10000.0

  override def toString: String = {
    val s = "id=" + id + "; name=" + name + "; sal=" + sal
    return s
  }
}

class MethodExec{
  var len: Float = _
  var wid: Float = _

  def print10by8(): Unit = {
    for (i <- 1 to 10){
      println("* " * 8)
//      for(j <- 1 to 8){
//        print("* ")
//      }
//      print("\n")

    }
  }

  def printArea(): Float = {
//    (this.len * this.wid).formatted("%.2f").toFloat
    "%.2f".format(this.len * this.wid).toFloat
  }
}

class CubeX{
  var len: Double = _
  var wid: Double = _
  var hig: Double = _

  def calVolumn(): Double = {
    this.len * this.wid * this.hig
  }

  def printVolumn(): Unit = {
    val stringFormat = "%.3f"
    println(stringFormat.format(calVolumn()))
  }
}
