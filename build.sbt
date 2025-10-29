import sbt.Keys.libraryDependencies

import scala.collection.immutable.Seq

ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "2.12.10"

lazy val root = (project in file("."))
  .settings(
    name := "kafka_prodCons",
      libraryDependencies ++= Seq(
        "org.apache.kafka" % "kafka-clients" % "3.8.0",             // Java API
        "org.apache.kafka" %% "kafka-streams-scala" % "3.8.0"       // Scala 2.12 API
    )
  )


