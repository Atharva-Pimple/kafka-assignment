import org.apache.kafka.clients.consumer.KafkaConsumer
import scala.jdk.CollectionConverters._
import java.util.Collections

object SimpleConsumer extends App {

  val props=kafkaConfig.consumerProperties()

  val consumer= new KafkaConsumer[String,String](props)
  consumer.subscribe(Collections.singletonList("sample-topic"))

  println("Listening for messages")

  while (true) {
    val records = consumer.poll(java.time.Duration.ofMillis(100)).asScala
    records.foreach(record=> println(s"Received: ${record.key()} -> ${record.value()} (partition: ${record.partition()}, offset: ${record.offset()})"))
  }
}
