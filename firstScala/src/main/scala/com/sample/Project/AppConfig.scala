package com.sample.Project

/**
 * ClassName     : AppConfig
 * Package       : com.sample.Project
 * Description   : 
 *
 * @Author : Robin G.
 * @Create : 2025-10-12 1:37 p.m. 
 * @Version : 1.0   
 */
object AppConfig {
  val DB_DRIVER = "com.mysql.cj.jdbc.Driver"
  // Assuming a database named 'transactions_db'
  val DB_URL = "jdbc:mysql://192.168.5.48:3306/assignment_db"
  val DB_USER = "delab"
  val DB_PASS = "abc123456"
  val BATCH_SIZE = 10000
  val FILENAME_TRANS = "/Users/xfguo/workspace/spark-warehouse/data/transactions_sample_100000.txt"
  val FILENAME_TRANS_100 = "/Users/xfguo/workspace/spark-warehouse/data/transactions_sample_100.txt"
  val FILENAME_PRODUCTS = "/Users/xfguo/workspace/spark-warehouse/data/products.txt"

  val INSERT_SQL =
    s"""
       |INSERT INTO transactions_scala2 (customer, trans_date, store, product_id, price, quantity)
       |VALUES (?, ?, ?, ?, ?, ?)
       |""".stripMargin

  val CPF_SQL =
    s"""
       |insert into co_purchased_frequency_scala2 (item_a, item_b, frequency)
       |with paired as
       |(
       |	select
       |		m1.product_id item_a,
       |		m2.product_id item_b
       |	from
       |		transactions_scala2 m1
       |	join transactions_scala2 m2 on
       |		m1.customer = m2.customer
       |		and m1.trans_date = m2.trans_date
       |		and m1.store = m2.store
       |	where
       |		m1.product_id != m2.product_id
       |)
       |select item_a, item_b, count(1) frequency
       |from paired
       |group by item_a, item_b
       |;""".stripMargin

//  val FETCH_TOP5_SQL =
//    """
//      |select item_a, item_b, frequency from temp_co_purchased_frequency limit ?;
//      |""".stripMargin
  val FETCH_TOP5_SQL ="""select * from temp_co_purchased_frequency
                        |where item_a in (
                        |select item_a from temp_co_purchased_frequency
                        |where frequency between 10 and 100)
                        |""".stripMargin

  val INITIAL = false
  val TEST_LIMIT = 100

}
