package com.joda.demo.kafka.consumer;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class CompletableEventConsumer {

  private final Map<String, CompletableFuture<Action>> futureActionMap = new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<Activity>> futureActivityMap =
      new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<Command>> futureCommandMap =
      new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<Notification>> futureNotificationMap =
      new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<Operation>> futureOperationMap =
      new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<Request>> futureRequestMap =
      new ConcurrentHashMap<>();

  public void registerActionFuture(String actionId, CompletableFuture<Action> future) {
    futureActionMap.put(actionId, future);
  }

  public void registerActivityFuture(String activityId, CompletableFuture<Activity> future) {
    futureActivityMap.put(activityId, future);
  }

  public void registerCommandFuture(String commandId, CompletableFuture<Command> future) {
    futureCommandMap.put(commandId, future);
  }

  public void registerNotificationFuture(
      String notificationId, CompletableFuture<Notification> future) {
    futureNotificationMap.put(notificationId, future);
  }

  public void registerOperationFuture(String operationId, CompletableFuture<Operation> future) {
    futureOperationMap.put(operationId, future);
  }

  public void registerRequestFuture(String requestId, CompletableFuture<Request> future) {
    futureRequestMap.put(requestId, future);
  }

  @KafkaListener(
      topics = "${kafka.topics.action}",
      groupId = "action-completable-group",
      containerFactory = "actionKafkaListenerContainerFactory",
      id = "action-completable")
  public void receive(Action action) {
    if (action == null || action.getActionId() == null) {
      // do nothing
      log.warn("action is null, ignoring");
      return;
    }
    CompletableFuture<Action> future = futureActionMap.remove(action.getActionId());
    if (future != null) {
      log.info("received action: Id:[{}]->[completable]", action.getActionId());
      future.complete(action);
    } else {
      log.warn("No action future found for Id: [{}]", action.getActionId());
    }
  }

  @KafkaListener(
      topics = "${kafka.topics.activity}",
      groupId = "activity-completable-group",
      containerFactory = "activityKafkaListenerContainerFactory",
      id = "activity-completable")
  public void receiveComplete(Activity activity) {

    if (activity == null || activity.getActivityId() == null) {
      // do nothing
      log.warn("activity is null, ignoring");
      return;
    }
    CompletableFuture<Activity> future = futureActivityMap.remove(activity.getActivityId());
    if (future != null) {
      log.info("received activity: Id:[{}]->[completable]", activity.getActivityId());
      future.complete(activity);
    } else {
      log.warn("No activity future found for Id: [{}]", activity.getActivityId());
    }
  }

  @KafkaListener(
      topics = "${kafka.topics.command}",
      groupId = "command-completable-group",
      containerFactory = "commandKafkaListenerContainerFactory",
      id = "command-completable")
  public void receive(Command command) {
    if (command == null || command.getCommandId() == null) {
      // do nothing
      log.warn("command is null, ignoring");
      return;
    }
    CompletableFuture<Command> future = futureCommandMap.remove(command.getCommandId());
    if (future != null) {
      log.info("received command: Id:[{}]->[completable]", command.getCommandId());
      future.complete(command);
    } else {
      log.warn("No command future found for Id: [{}]", command.getCommandId());
    }
  }

  @KafkaListener(
      topics = "${kafka.topics.notification}",
      groupId = "notification-completable-group",
      containerFactory = "notificationKafkaListenerContainerFactory",
      id = "notification-completable")
  public void receive(Notification notification) {
    if (notification == null || notification.getNotificationId() == null) {
      // do nothing
      log.warn("notification is null, ignoring");
      return;
    }
    CompletableFuture<Notification> future =
        futureNotificationMap.remove(notification.getNotificationId());
    if (future != null) {
      log.info("received notification: Id:[{}]->[completable]", notification.getNotificationId());
      future.complete(notification);
    } else {
      log.warn("No notification future found for Id: [{}]", notification.getNotificationId());
    }
  }

  @KafkaListener(
      topics = "${kafka.topics.request}",
      groupId = "request-completable-group",
      containerFactory = "requestKafkaListenerContainerFactory",
      id = "request-completable")
  public void receive(Request request) {
    if (request == null || request.getRequestId() == null) {
      // do nothing
      log.warn("request is null, ignoring");
      return;
    }
    CompletableFuture<Request> future = futureRequestMap.remove(request.getRequestId());
    if (future != null) {
      log.info("received request: Id:[{}]->[completable]", request.getRequestId());
      future.complete(request);
    } else {
      log.warn("No request future found for Id: [{}]", request.getRequestId());
    }
  }
}
