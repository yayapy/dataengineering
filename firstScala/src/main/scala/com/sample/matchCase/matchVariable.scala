package com.sample.matchCase

/**
 * ClassName     : matchVariable
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 1:43 p.m. 
 * @Version : 1.0   
 */
object matchVariable {
  def main(args: Array[String]): Unit = {
    val ch = 'V'
    ch match{
      case '+' => println("OK~")
      case mychar => println("OK~ " + mychar)
      case _ => println("Bye~")
    }

    f1 match {
      case '+' => println("OK~")
      case mychar => println("OK~ " + mychar)
      case _ => println("Bye~")
    }

  }

  def f1(): Char={
    'D'
  }

}
