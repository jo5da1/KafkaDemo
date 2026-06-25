package com.joda.demo.kafka.producer;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EventProducer {

  private final String topicAction;
  private final String topicActivity;
  private final String topicCommand;
  private final String topicOperation;
  private final String topicNotification;
  private final String topicRequest;

  private final KafkaTemplate<String, Action> kafkaTemplateAction;
  private final KafkaTemplate<String, Activity> kafkaTemplateActivity;
  private final KafkaTemplate<String, Command> kafkaTemplateCommand;
  private final KafkaTemplate<String, Operation> kafkaTemplateOperation;
  private final KafkaTemplate<String, Notification> kafkaTemplateNotification;
  private final KafkaTemplate<String, Request> kafkaTemplateRequest;

  EventProducer(
      @Value("${kafka.topics.action}") String topicAction,
      @Value("${kafka.topics.activity}") String topicActivity,
      @Value("${kafka.topics.command}") String topicCommand,
      @Value("${kafka.topics.operation}") String topicOperation,
      @Value("${kafka.topics.notification}") String topicNotification,
      @Value("${kafka.topics.request}") String topicRequest,
      KafkaTemplate<String, Action> kafkaTemplateAction,
      KafkaTemplate<String, Activity> kafkaTemplateActivity,
      KafkaTemplate<String, Command> kafkaTemplateCommand,
      KafkaTemplate<String, Operation> kafkaTemplateOperation,
      KafkaTemplate<String, Notification> kafkaTemplateNotification,
      KafkaTemplate<String, Request> kafkaTemplateRequest) {
    //
    this.topicAction = topicAction;
    this.topicActivity = topicActivity;
    this.topicCommand = topicCommand;
    this.topicOperation = topicOperation;
    this.topicNotification = topicNotification;
    this.topicRequest = topicRequest;
    //
    //
    this.kafkaTemplateAction = kafkaTemplateAction;
    this.kafkaTemplateActivity = kafkaTemplateActivity;
    this.kafkaTemplateCommand = kafkaTemplateCommand;
    this.kafkaTemplateOperation = kafkaTemplateOperation;
    this.kafkaTemplateNotification = kafkaTemplateNotification;
    this.kafkaTemplateRequest = kafkaTemplateRequest;
    //
  }

  public void send(Action action) {
    log.info("sending topic:[{}], action: Id:[{}]", topicAction, action.getActionId());
    kafkaTemplateAction.send(topicAction, action);
  }

  public void send(Activity activity) {
    log.info("sending topic:[{}], activity: Id:[{}]", topicActivity, activity.getActivityId());
    kafkaTemplateActivity.send(topicActivity, activity);
  }

  public void send(Command command) {
    log.info("sending topic:[{}], command: Id:[{}]", topicCommand, command.getCommandId());
    kafkaTemplateCommand.send(topicCommand, command);
  }

  public void send(Operation operation) {
    log.info("sending topic:[{}], operation: Id:[{}]", topicOperation, operation.getOperationId());
    kafkaTemplateOperation.send(topicOperation, operation);
  }

  public void send(Notification notification) {
    log.info(
        "sending topic:[{}], notification: Id:[{}]",
        topicNotification,
        notification.getNotificationId());
    kafkaTemplateNotification.send(topicNotification, notification);
  }

  public void send(Request request) {
    log.info("sending topic:[{}], request: Id:[{}]", topicRequest, request.getRequestId());
    kafkaTemplateRequest.send(topicRequest, request);
  }
}
