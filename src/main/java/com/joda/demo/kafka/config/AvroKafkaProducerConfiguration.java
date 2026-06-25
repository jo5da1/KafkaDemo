package com.joda.demo.kafka.config;

import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import io.confluent.kafka.serializers.KafkaAvroSerializer;
import java.util.HashMap;
import java.util.Map;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

@Configuration
public class AvroKafkaProducerConfiguration {

  @Value("${spring.kafka.bootstrap-servers}")
  private String bootstrapServer;

  @Value("${spring.kafka.producer.client-id}")
  private String clientId;

  @Value("${spring.kafka.producer.properties.schema.registry.url}")
  private String schemaRegistryUrl;

  private Map<String, Object> baseProps(String suffix) {

    Map<String, Object> props = new HashMap<>();

    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);
    props.put(ProducerConfig.CLIENT_ID_CONFIG, clientId + suffix);

    props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaAvroSerializer.class);

    props.put("schema.registry.url", schemaRegistryUrl);

    return props;
  }

  private <T> ProducerFactory<String, T> createProducerFactory(String suffix) {
    return new DefaultKafkaProducerFactory<>(baseProps(suffix));
  }

  @Bean
  public ProducerFactory<String, UserCommand> userCommandProducerFactory() {
    return createProducerFactory("-user-command");
  }

  @Bean
  public KafkaTemplate<String, UserCommand> kafkaTemplateUserCommand(
      ProducerFactory<String, UserCommand> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, UserRequest> userRequestProducerFactory() {
    return createProducerFactory("-user-request");
  }

  @Bean
  public KafkaTemplate<String, UserRequest> kafkaTemplateUserRequest(
      ProducerFactory<String, UserRequest> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }
}
