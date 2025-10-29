import org.apache.kafka.clients.consumer.ConsumerConfig

import java.util.Properties

object kafkaConfig {
  def baseProperties(): Properties={
    val props= new Properties()
    props.put("bootstrap.servers","172.26.138.74:9092")
    props
  }

  def consumerProperties(): Properties={
    val props=baseProperties()
    props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
    props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer")
    props.put("group.id", "scala-consumer-group")
    props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
    props
  }

  def producerProperties(): Properties={
    val props=baseProperties()
    props.put("key.serializer","org.apache.kafka.common.serialization.StringSerializer")
    props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")
    props
  }
}
