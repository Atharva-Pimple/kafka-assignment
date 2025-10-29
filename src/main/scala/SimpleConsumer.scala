import org.apache.kafka.clients.consumer.{ConsumerConfig, KafkaConsumer}
import scala.jdk.CollectionConverters._
import java.util.{Collections, Properties}

object SimpleConsumer extends App {
  val props= new Properties()
  props.put("bootstrap.servers","172.26.138.74:9092")
  props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
  props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
  props.put("group.id", "scala-consumer-group")
  props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")

  val consumer= new KafkaConsumer[String,String](props)
  consumer.subscribe(Collections.singletonList("sample-topic"))

  println("Listening for messages")

  while (true) {
    val records = consumer.poll(java.time.Duration.ofMillis(100)).asScala
    records.foreach(record=> println(s"Received: ${record.key()} -> ${record.value()} (partition: ${record.partition()}, offset: ${record.offset()})"))
  }
}
