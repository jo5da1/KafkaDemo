package com.joda.demo.kafka.consumer;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Request;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EventConsumer {

  @KafkaListener(
      topics = "${kafka.topics.action}",
      groupId = "action-group",
      containerFactory = "actionKafkaListenerContainerFactory",
      id = "action")
  public void receive(Action action) {
    log.info("received action: Id:[{}]", action.getActionId());
  }

  @KafkaListener(
      topics = "${kafka.topics.activity}",
      groupId = "activity-group",
      containerFactory = "activityKafkaListenerContainerFactory",
      id = "activity")
  public void receive(Activity activity) {
    log.info("received activity: Id:[{}]", activity.getActivityId());
  }

  @KafkaListener(
      topics = "${kafka.topics.command}",
      groupId = "command-group",
      containerFactory = "commandKafkaListenerContainerFactory",
      id = "command")
  public void receive(Command command) {
    log.info("received command: Id:[{}]", command.getCommandId());
  }

  @KafkaListener(
      topics = "${kafka.topics.notification}",
      groupId = "notification-group",
      containerFactory = "notificationKafkaListenerContainerFactory",
      id = "notification")
  public void receive(Notification notification) {
    log.info("received notification: Id:[{}]", notification.getNotificationId());
  }

  @KafkaListener(
      topics = "${kafka.topics.request}",
      groupId = "request-group",
      containerFactory = "requestKafkaListenerContainerFactory",
      id = "request")
  public void receive(Request request) {
    log.info("received request: Id:[{}]", request.getRequestId());
  }
}
