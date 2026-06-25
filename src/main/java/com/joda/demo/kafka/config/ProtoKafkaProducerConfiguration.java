package com.joda.demo.kafka.config;

import com.joda.demo.event.proto.UserActivity;
import com.joda.demo.event.proto.UserOperation;
import io.confluent.kafka.serializers.protobuf.KafkaProtobufSerializer;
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
public class ProtoKafkaProducerConfiguration {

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
    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, KafkaProtobufSerializer.class);

    props.put("schema.registry.url", schemaRegistryUrl);

    return props;
  }

  private <T> ProducerFactory<String, T> createProducerFactory(String suffix) {
    return new DefaultKafkaProducerFactory<>(baseProps(suffix));
  }

  @Bean
  public ProducerFactory<String, UserActivity> userActivityProducerFactory() {
    return createProducerFactory("-user-activity");
  }

  @Bean
  public KafkaTemplate<String, UserActivity> kafkaTemplateUserActivity(
      ProducerFactory<String, UserActivity> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, UserOperation> userOperationProducerFactory() {
    return createProducerFactory("-user-operation");
  }

  @Bean
  public KafkaTemplate<String, UserOperation> kafkaTemplateUserOperation(
      ProducerFactory<String, UserOperation> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }
}
