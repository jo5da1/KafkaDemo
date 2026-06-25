package com.joda.demo.kafka.consumer;

import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AvroEventConsumer {

  @KafkaListener(
      topics = "${kafka.topics.avro.user.command}",
      groupId = "user-command-group",
      containerFactory = "userCommandKafkaListenerContainerFactory",
      id = "user-command")
  public void receive(UserCommand userCommand) {
    log.info("received userCommand: Id:[{}]", userCommand.getCommandId());
  }

  @KafkaListener(
      topics = "${kafka.topics.avro.user.request}",
      groupId = "user-request-group",
      containerFactory = "userRequestKafkaListenerContainerFactory",
      id = "user-request")
  public void receive(UserRequest userRequest) {
    log.info("received userRequest: Id:[{}]", userRequest.getRequestId());
  }
}
