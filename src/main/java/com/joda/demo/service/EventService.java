package com.joda.demo.service;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
import com.joda.demo.kafka.consumer.CompletableEventConsumer;
import com.joda.demo.kafka.producer.EventProducer;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class EventService {
  private EventProducer eventProducer;
  private CompletableEventConsumer eventConsumer;

  public void send(CompletableFuture<Action> future, Action action) {
    eventConsumer.registerActionFuture(action.getActionId(), future);
    eventProducer.send(action);
  }

  public void send(CompletableFuture<Activity> future, Activity activity) {
    eventConsumer.registerActivityFuture(activity.getActivityId(), future);
    eventProducer.send(activity);
  }

  public void send(CompletableFuture<Command> future, Command command) {
    eventConsumer.registerCommandFuture(command.getCommandId(), future);
    eventProducer.send(command);
  }

  public void send(CompletableFuture<Notification> future, Notification notification) {
    eventConsumer.registerNotificationFuture(notification.getNotificationId(), future);
    eventProducer.send(notification);
  }

  public void send(CompletableFuture<Operation> future, Operation operation) {
    eventConsumer.registerOperationFuture(operation.getOperationId(), future);
    eventProducer.send(operation);
  }

  public void send(CompletableFuture<Request> future, Request request) {
    eventConsumer.registerRequestFuture(request.getRequestId(), future);
    eventProducer.send(request);
  }
}
