package com.joda.demo.kafka.config;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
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
import org.springframework.kafka.support.serializer.JacksonJsonSerializer;

@Configuration
public class KafkaProducerConfiguration {

  @Value("${spring.kafka.bootstrap-servers}")
  private String bootstrapServer;

  @Value("${spring.kafka.producer.client-id}")
  private String clientId;

  private Map<String, Object> baseProps(String suffix) {

    Map<String, Object> props = new HashMap<>();

    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServer);
    props.put(ProducerConfig.CLIENT_ID_CONFIG, clientId + suffix);

    props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JacksonJsonSerializer.class);

    return props;
  }

  private <T> ProducerFactory<String, T> createProducerFactory(String suffix) {
    return new DefaultKafkaProducerFactory<>(baseProps(suffix));
  }

  @Bean
  public ProducerFactory<String, Action> actionProducerFactory() {
    return createProducerFactory("-action");
  }

  @Bean
  public KafkaTemplate<String, Action> kafkaTemplateAction(
      ProducerFactory<String, Action> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, Activity> activityProducerFactory() {
    return createProducerFactory("-activity");
  }

  @Bean
  public KafkaTemplate<String, Activity> kafkaTemplateActivity(
      ProducerFactory<String, Activity> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, Command> commandProducerFactory() {
    return createProducerFactory("-command");
  }

  @Bean
  public KafkaTemplate<String, Command> kafkaTemplateCommand(
      ProducerFactory<String, Command> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, Operation> operationProducerFactory() {
    return createProducerFactory("-operation");
  }

  @Bean
  public KafkaTemplate<String, Operation> kafkaTemplateOperation(
      ProducerFactory<String, Operation> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, Notification> notificationProducerFactory() {
    return createProducerFactory("-notification");
  }

  @Bean
  public KafkaTemplate<String, Notification> kafkaTemplateNotification(
      ProducerFactory<String, Notification> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }

  @Bean
  public ProducerFactory<String, Request> requestProducerFactory() {
    return createProducerFactory("-request");
  }

  @Bean
  public KafkaTemplate<String, Request> kafkaTemplateRequest(
      ProducerFactory<String, Request> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
  }
}
