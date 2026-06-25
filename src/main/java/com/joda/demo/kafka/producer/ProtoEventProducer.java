package com.joda.demo.kafka.producer;

import com.joda.demo.event.proto.UserActivity;
import com.joda.demo.event.proto.UserOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProtoEventProducer {

  private final String topicProtoUserActivity;
  private final String topicProtoUserOperation;

  private final KafkaTemplate<String, UserActivity> kafkaTemplateProtoUserActivity;
  private final KafkaTemplate<String, UserOperation> kafkaTemplateProtoUserOperation;

  ProtoEventProducer(
      @Value("${kafka.topics.proto.user.activity}") String topicProtoUserActivity,
      @Value("${kafka.topics.proto.user.operation}") String topicProtoUserOperation,
      KafkaTemplate<String, UserActivity> kafkaTemplateProtoUserActivity,
      KafkaTemplate<String, UserOperation> kafkaTemplateProtoUserOperation) {
    //
    //
    this.topicProtoUserActivity = topicProtoUserActivity;
    this.topicProtoUserOperation = topicProtoUserOperation;
    //
    //
    this.kafkaTemplateProtoUserActivity = kafkaTemplateProtoUserActivity;
    this.kafkaTemplateProtoUserOperation = kafkaTemplateProtoUserOperation;
  }

  public void send(UserActivity userActivity) {
    log.info("sending topic:[{}], userActivity:[{}]", topicProtoUserActivity, userActivity);
    kafkaTemplateProtoUserActivity.send(topicProtoUserActivity, userActivity);
  }

  public void send(UserOperation userOperation) {
    log.info("sending topic:[{}], userOperation:[{}]", topicProtoUserOperation, userOperation);
    kafkaTemplateProtoUserOperation.send(topicProtoUserOperation, userOperation);
  }
}
