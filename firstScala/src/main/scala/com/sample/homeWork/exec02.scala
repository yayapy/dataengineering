package com.sample.homeWork

/**
 * ClassName     : exec02
 * Package       : com.sample.homeWork
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-08 9:01 p.m. 
 * @Version : 1.0   
 */
object exec02 {
  def main(args: Array[String]): Unit = {
    import java.util.{HashMap => JavaHashMap}
    import collection.mutable.{HashMap => ScalaHashMap, Map => ScalaMap}

    val javaMap = new JavaHashMap[Int, String]
    javaMap.put(1, "One")
    javaMap.put(2, "Two")
    javaMap.put(3, "Three")
    javaMap.put(4, "Four")
    javaMap.put(5, "Five")

    val scalaMap = new ScalaHashMap[Int, String]
    for (key <- javaMap.keySet().toArray){
      scalaMap += (key.asInstanceOf[Int] -> javaMap.get(key))
    }
    println(scalaMap.mkString(" "))
  }

}
