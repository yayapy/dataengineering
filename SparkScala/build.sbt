ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.12.20"

lazy val root = (project in file("."))
  .settings(
    name := "SparkScala"
  )

scalaVersion := "2.12.20" // MUST match a version supported by Spark
val sparkVersion = "3.5.0"

libraryDependencies ++= Seq(
  // Use %% for Scala artifacts like Spark Core
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-sql" % sparkVersion,
  // 2. The Databricks spark-xml dependency (MANDATORY for reading XML)
  // The '%%' automatically appends the Scala version (e.g., _2.12)
  "com.databricks" %% "spark-xml" % "0.18.0",  // Use a recent version compatible with Spark 3.x
  // 3. MySQL JDBC Connector (for connecting Spark to MySQL databases)
  "mysql" % "mysql-connector-java" % "8.0.33" // Use a recent, stable version
  // 2. Spark Streaming dependency (Requested)
//  "org.apache.spark" %% "spark-streaming" % sparkVersion % "provided"

)