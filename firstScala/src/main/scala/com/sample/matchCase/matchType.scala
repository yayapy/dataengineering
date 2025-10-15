package com.sample.matchCase

/**
 * ClassName     : matchType
 * Package       : com.sample.matchCase
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-11 1:49 p.m. 
 * @Version : 1.0   
 */
object matchType {
  def main(args: Array[String]): Unit = {
    val a = 4
    val obj = if (a == 1) 1
              else if(a == 2) "2"
              else if (a == 3) BigInt(3)
              else if(a == 4) Map("aa" -> 1)

//    val res= obj match{
//      case a: Int => "Object is a Integer"
//      case b: String => "Object is a String"
//      case c: BigInt => "Object is a BigInt"
//      case d: Map[String, Int] => "Object is a map"
//      case _ => "Object is nothing"
//    }

    obj match {
      case a: Int => println("Object is a Integer")
      case b: String => println("Object is a String")
      case c: BigInt => println("Object is a BigInt")
      case d: Map[String, Int] => println("Object is a map")
      case _ => println("Object is nothing")
    }
  }

}
