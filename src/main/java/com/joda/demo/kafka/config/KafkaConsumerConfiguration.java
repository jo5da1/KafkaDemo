package com.joda.demo.kafka.config;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Request;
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
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

@EnableKafka
@Configuration
public class KafkaConsumerConfiguration {

  @Value("${spring.kafka.bootstrap-servers}")
  private String bootstrapServer;

  @Value("${spring.kafka.consumer.group-id}")
  private String groupId;

  private Map<String, Object> baseProps() {
    Map<String, Object> props = new HashMap<>();

    props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);
    props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);

    return props;
  }

  @Bean
  public ConsumerFactory<String, Action> actionConsumerFactory() {
    JacksonJsonDeserializer<Action> deserializer = new JacksonJsonDeserializer<>(Action.class);
    deserializer.addTrustedPackages("com.test.demo.event");
    return new DefaultKafkaConsumerFactory<>(baseProps(), new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, Action>
      actionKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, Action> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(actionConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, Activity> activityConsumerFactory() {
    JacksonJsonDeserializer<Activity> deserializer = new JacksonJsonDeserializer<>(Activity.class);
    deserializer.addTrustedPackages("com.test.demo.event");
    return new DefaultKafkaConsumerFactory<>(baseProps(), new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, Activity>
      activityKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, Activity> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(activityConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, Command> commandConsumerFactory() {
    JacksonJsonDeserializer<Command> deserializer = new JacksonJsonDeserializer<>(Command.class);
    deserializer.addTrustedPackages("com.test.demo.event");
    return new DefaultKafkaConsumerFactory<>(baseProps(), new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, Command>
      commandKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, Command> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(commandConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, Notification> notificationConsumerFactory() {
    JacksonJsonDeserializer<Notification> deserializer =
        new JacksonJsonDeserializer<>(Notification.class);
    deserializer.addTrustedPackages("com.test.demo.event");
    return new DefaultKafkaConsumerFactory<>(baseProps(), new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, Notification>
      notificationKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, Notification> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(notificationConsumerFactory());
    return factory;
  }

  @Bean
  public ConsumerFactory<String, Request> requestConsumerFactory() {
    JacksonJsonDeserializer<Request> deserializer = new JacksonJsonDeserializer<>(Request.class);
    deserializer.addTrustedPackages("com.test.demo.event");
    return new DefaultKafkaConsumerFactory<>(baseProps(), new StringDeserializer(), deserializer);
  }

  @Bean
  public ConcurrentKafkaListenerContainerFactory<String, Request>
      requestKafkaListenerContainerFactory() {
    ConcurrentKafkaListenerContainerFactory<String, Request> factory =
        new ConcurrentKafkaListenerContainerFactory<>();
    factory.setConsumerFactory(requestConsumerFactory());
    return factory;
  }
}
