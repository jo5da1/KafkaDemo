package com.joda.demo.kafka.config;

import static io.confluent.kafka.serializers.AbstractKafkaSchemaSerDeConfig.SCHEMA_REGISTRY_URL_CONFIG;

import com.joda.demo.event.proto.UserActivity;
import com.joda.demo.event.proto.UserOperation;
import io.confluent.kafka.serializers.protobuf.KafkaProtobufDeserializer;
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
public class ProtoKafkaConsumerConfiguration {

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
    // This can be in yml file
    // spring.kafka.consumer.properties.specific.protobuf.value.type=com.test.demo.event.proto.UserActivity
    // props.put("specific.protobuf.value.type", "com.test.demo.event.proto.UserActivity");
    return props;
  }

  @Bean
  public ConsumerFactory<String, UserActivity> userActivityConsumerFactory() {

    Map<String, Object> props = baseProps();
    props.put("specific.protobuf.value.type", "com.joda.demo.event.proto.UserActivity");

    KafkaProtobufDeserializer<UserActivity> deserializer = new KafkaProtobufDeserializer<>();
    deserializer.configure(props, false);
    return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, UserActivity>
      userActivityKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, UserActivity> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(userActivityConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, UserOperation> userOperationConsumerFactory() {

    Map<String, Object> props = baseProps();
    props.put("specific.protobuf.value.type", "com.joda.demo.event.proto.UserOperation");

    KafkaProtobufDeserializer<UserOperation> deserializer = new KafkaProtobufDeserializer<>();
    deserializer.configure(props, false);
    return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, UserOperation>
      userOperationKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, UserOperation> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(userOperationConsumerFactory());
    return factory;
  }
}
