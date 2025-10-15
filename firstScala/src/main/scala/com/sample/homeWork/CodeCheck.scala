package com.sample.homeWork

import io.circe.generic.codec.DerivedAsObjectCodec.deriveCodec
import io.circe.jawn.decode
import io.circe.{Decoder, Error}

/**
 * ClassName     : CodeCheck
 * Package       : com.sample.homeWork
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-12 3:54 p.m. 
 * @Version : 1.0   
 */

case class custOrder(
                      order_id: Int,
                      customer_id: Int,
                      product_id: String,
                      price: Double
                    )

object CodeCheck {
  def main(args: Array[String]): Unit = {
    val dataRow: String =
      """{"order_id": 1234, "customer_id": 100, "product_id": "A123", "price": 12.45}
        |{"order_id": 1235, "customer_id": 101, "product_id": "A124", "price": 42.45}
        |{"order_id": 1236, "customer_id": 100, "product_id": "A125", "price": 22.99}
        |{"order_id": "1236", "customer": 100, "product_id": "A125", "price": 22.99}
        |""".stripMargin

    val data : List[String] = dataRow.split('\n').toList
    println(data)

    val jData = data.map(decode[custOrder])
    println(jData)
//    val successJData = jData.filter(successfulData02)
//    val successJDataRight = successJData.map(_.fold(
//      error => {List.empty[custOrder]},
//      tx => tx
//    ))
    val successOrders: List[custOrder] = jData.flatMap(_.toOption)
    val successOrdersMap:List[Map[String, Any]] = successOrders.map{
      obj =>
        Map("order_id" -> obj.order_id,
          "customer_id" -> obj.customer_id,
          "product_id" -> obj.product_id,
          "price" -> obj.price
        )
    }
//    println("successOrdersMap=" + successOrdersMap)
    for (item <- successOrdersMap){
      println(s"""Type=${item.getClass}, order_id=${item.getOrElse("order_id", None)}, customer_id=${item.getOrElse("customer_id", None)}""")
    }

//    tollFee(100000)
//    println("------------------")
//    println(tollFee2(100000, 0)._2)

  }

  def rToJ(js: String): Either[Error, custOrder] = {
    decode[custOrder](js)
  }

  def successfulData02(data: Either[Error, custOrder]): Boolean = {
    data match {
      case Right(data) => true
      case Left(error) => false
      case _ => false
    }
  }

//  def tollFee(amount: Double): Unit={
//
//    var balance = amount
//    var pass: Int = 0
//    while (balance > 1000) {
//      if (balance > 50000) {
//        balance -= balance * 0.05
//      } else if (balance <= 50000) {
//        balance -= 1000
//      }
//      pass += 1
//    }
//
//    println(s"Can pass ${pass} times with ${amount}")
//
//  }
//
//  def tollFee2(t: (Double, Int)): (Double, Int)={
//    if (t._1 < 1000){
//      (t._1, t._2)
//    }else if (t._1 > 50000) {
//      val newAmount = t._1 - t._1 * 0.05
//      val newPass = t._2 + 1
//      tollFee2(newAmount, newPass)
//    }else if (t._1 <= 50000) {
//      val newAmount = t._1 - 1000
//      val newPass = t._2 + 1
//      tollFee2(newAmount, newPass)
//    }else {t}
//  }

}

