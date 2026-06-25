package com.joda.demo.kafka.config;

import static io.confluent.kafka.serializers.AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG;

import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import io.confluent.kafka.serializers.KafkaAvroDeserializer;
import io.confluent.kafka.serializers.KafkaAvroDeserializerConfig;
import java.util.HashMap;
import java.util.Map;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;

@EnableKafka
@Configuration
public class AvroKafkaConsumerConfiguration {

  @Value("${spring.kafka.bootstrap-servers}")
  private String bootstrapServer;

  @Value("${spring.kafka.consumer.group-id}")
  private String groupId;

  @Value("${spring.kafka.consumer.properties.schema.registry.url}")
  private String schemaRegistryUrl;

  private Map<String, Object> baseProps() {
    Map<String, Object> props = new HashMap<>();

    props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);
    props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);

    props.put(SCHEMA_REGISTRY_URL_CONFIG, schemaRegistryUrl);
    props.put(KafkaAvroDeserializerConfig.SPECIFIC_AVRO_READER_CONFIG, true);
    return props;
  }

  @Bean
  public ConsumerFactory<String, UserCommand> userCommandConsumerFactory() {
    Map<String, Object> props = baseProps();
    return new DefaultKafkaConsumerFactory(
        props, new StringDeserializer(), new KafkaAvroDeserializer());
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, UserCommand>
      userCommandKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, UserCommand> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(userCommandConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, UserRequest> userRequestConsumerFactory() {
    Map<String, Object> props = baseProps();
    return new DefaultKafkaConsumerFactory(
        props, new StringDeserializer(), new KafkaAvroDeserializer());
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, UserRequest>
      userRequestKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, UserRequest> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(userRequestConsumerFactory());
    return factory;
  }
}
