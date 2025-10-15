package com.sample.Project

/**
 * ClassName     : DataModels
 * Package       : com.sample.Project
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-12 1:24 p.m. 
 * @Version : 1.0   
 */
case class Item(
                 item: String,
                 price: Double,
                 quantity: Double
               )

case class Transaction(
                        customer: Int,
                        date: String,
                        itemList: List[Item],
                        store: String
                      )

case class TransDetail(
                        customer: Int,
                        date: String,
                        store: String,
                        item: String,
                        price: Double,
                        quantity: Double
                      )

case class TableRecord(
                        product_a: String,
                        product_b: String,
                        frequency: Double
                      )

case class CoOccurrenceResult(
                               product_id: String,
                               product_name: String,
                               frequency: Double
                             )

case class CoOccurrenceResult_final(
                                     product_id: String,
                                     product_name: String,
                                     recommendations: List[CoOccurrenceResult]
                             )