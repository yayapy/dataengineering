package com.sample.arrayDemo

import scala.collection.mutable.ArrayBuffer
import scala.jdk.CollectionConverters._ // Import the converters

/**
 * ClassName     : ArraytoArrayList
 * Package       : com.sample.arrayDemo
 * Description   :
 *
 * @Author : Robin G.
 * @Create : 2025-10-09 11:03 p.m.
 * @Version : 1.0
 */
object ArraytoArrayList {
  def main(args: Array[String]): Unit = {
    // 1. ArrayBuffer is mutable, which is fine for .asJava
    val arr = ArrayBuffer("1", "2", "3")

    // The import for converters is correct
    import scala.jdk.CollectionConverters._ // Re-importing inside def is fine, or keep it at the top

    // 2. ISSUE: You must use .asJava to convert the Scala ArrayBuffer to a Java List
    val javaList: java.util.List[String] = arr.asJava

    // 3. Pass the resulting Java List to ProcessBuilder
    val javaArr = new ProcessBuilder(javaList)

    // 4. The command() method returns the Java List of the command arguments
    val arrList = javaArr.command()

    // Output: [1, 2, 3] (A Java List printed by println)
    println(arrList)
  }
}