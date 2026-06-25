package com.joda.demo.kafka.consumer;

import com.joda.demo.event.proto.UserActivity;
import com.joda.demo.event.proto.UserOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ProtoEventConsumer {

  @KafkaListener(
      topics = "${kafka.topics.proto.user.activity}",
      groupId = "user-activity-group",
      containerFactory = "userActivityKafkaListenerContainerFactory",
      id = "user-activity")
  public void receive(UserActivity userActivity) {
    log.info("received userActivity: Id:[{}]", userActivity.getActivityId());
  }

  @KafkaListener(
      topics = "${kafka.topics.proto.user.operation}",
      groupId = "user-operation-group",
      containerFactory = "userOperationKafkaListenerContainerFactory",
      id = "user-operation")
  public void receive(UserOperation userOperation) {
    log.info("received userOperation: Id:[{}]", userOperation.getOperationId());
  }
}
