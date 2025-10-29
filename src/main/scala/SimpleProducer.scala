import org.apache.kafka.clients.producer.{KafkaProducer, ProducerRecord}

import java.util.Properties
import scala.util.Random

object SimpleProducer extends App {
  val props= new Properties()
  props.put("bootstrap.servers","172.26.138.74:9092")
  props.put("key.serializer","org.apache.kafka.common.serialization.StringSerializer")
  props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")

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
