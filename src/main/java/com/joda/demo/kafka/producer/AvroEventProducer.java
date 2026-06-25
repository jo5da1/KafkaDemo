package com.joda.demo.kafka.producer;

import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AvroEventProducer {

  private final String topicAvroUserCommand;
  private final String topicAvroUserRequest;
  private final KafkaTemplate<String, UserCommand> kafkaTemplateUserCommand;
  private final KafkaTemplate<String, UserRequest> kafkaTemplateUserRequest;

  AvroEventProducer(
      @Value("${kafka.topics.avro.user.command}") String topicAvroUserCommand,
      @Value("${kafka.topics.avro.user.request}") String topicAvroUserRequest,
      KafkaTemplate<String, UserCommand> kafkaTemplateUserCommand,
      KafkaTemplate<String, UserRequest> kafkaTemplateUserRequest) {
    //
    //
    this.topicAvroUserCommand = topicAvroUserCommand;
    this.topicAvroUserRequest = topicAvroUserRequest;
    //
    //
    this.kafkaTemplateUserCommand = kafkaTemplateUserCommand;
    this.kafkaTemplateUserRequest = kafkaTemplateUserRequest;
  }

  public void send(UserCommand userCommand) {
    log.info(
        "sending topic:[{}], userCommand: Id:[{}]",
        topicAvroUserCommand,
        userCommand.getCommandId());
    kafkaTemplateUserCommand.send(topicAvroUserCommand, userCommand);
  }

  public void send(UserRequest userRequest) {
    log.info(
        "sending topic:[{}], userRequest: Id:[{}]",
        topicAvroUserRequest,
        userRequest.getRequestId());
    kafkaTemplateUserRequest.send(topicAvroUserRequest, userRequest);
  }
}
