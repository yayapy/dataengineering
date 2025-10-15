package com.sample.forthScala

/**
 * ClassName     : functionDemo01
 * Package       : com.sample.forthScala
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-09-26 5:03 p.m. 
 * @Version : 1.0   
 */
object functionDemo01 {
  def main(args: Array[String]): Unit={
    lazy val res = sum(1,2,3,4,5,6)
    println(res)
    def f = "function test"
    println(f)

    try {
      for (i <- 5 to 1 by -1) {
        print("ln=" + i)
      }
//      throw new Exception("Enum Error")
      throw new Exception("General Error")
    }catch {
      case ex: ArithmeticException => println("ArithmeticException")
      case ex: Exception => println("general exception")
    }finally {
      println("finished")
    }
  }

  def sum(n1:Int, args: Int*):Int = {
    var res: Int = n1
    for (i <- args) {
      res += i
    }

    return res
  }

}
