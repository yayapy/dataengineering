package com.sample.caseClass

/**
 * ClassName     : caseClass01
 * Package       : com.sample.caseClass
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-13 1:15 p.m. 
 * @Version : 1.0   
 */
object caseClass01 {
  def main(args: Array[String]): Unit = {
    println("main..")

    val d : Dollar = new Dollar(1000)
    println(d.hashCode() + "; " + d.copy().hashCode())
    println(d.toString)

    val arr = Array(Dollar(1000.0), Currency(2000.0, "rmb"), NoAmount, "N/A")
    for (amt <- arr) {
          val result = amt match {
            case Dollar(v) => "$" + v
            case Currency(v, u) => u + "" + v
            case NoAmount => ""
            case _ =>
          }
      println(amt + ": " + result)
    }

    val amt =Currency(29.95, "RMB")
    val amt1 = amt.copy()
    val amt2 = amt.copy(value=99.95)
    val amt3 = amt.copy(unit="CAD")

    println("amt=" + amt + ";" + amt.hashCode())
    println("amt1=" + amt1 + ";" + amt1.hashCode())
    println("amt2=" + amt2 + ";" + amt2.hashCode())
    println("amt3=" + amt3 + ";" + amt3.hashCode())


  }

}

//abstract class
abstract class Amount
// case class Dollar entends from Amount
case class Dollar(value: Double) extends Amount
// cass class Currency entends from Amount
case class Currency(value: Double, unit: String) extends Amount
// No parameter
case object NoAmount extends Amount