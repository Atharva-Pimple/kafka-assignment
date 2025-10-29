import org.apache.kafka.clients.producer.{KafkaProducer, ProducerRecord}

import scala.util.Random

object SimpleProducer extends App {

  val props=kafkaConfig.producerProperties()
  val producer=new KafkaProducer[String,String](props)

  val random=new Random
  for (i <- 1 to 10 ){
    val value=random.nextInt(100)
    val record=new ProducerRecord[String,String]("sample-topic",s"key-$i", s"value-$value")
    producer.send(record)
    println(s"sent message: key-$i -> value-$value")
  }

  producer.close()
}
