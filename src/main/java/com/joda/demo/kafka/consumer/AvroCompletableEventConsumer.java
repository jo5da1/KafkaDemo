package com.joda.demo.kafka.consumer;

import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class AvroCompletableEventConsumer {

  private final Map<String, CompletableFuture<UserCommand>> futureUserCommandMap =
      new ConcurrentHashMap<>();

  private final Map<String, CompletableFuture<UserRequest>> futureUserRequestMap =
      new ConcurrentHashMap<>();

  public void registerUserCommandFuture(String commandId, CompletableFuture<UserCommand> future) {
    futureUserCommandMap.put(commandId, future);
  }

  public void registerUserRequestFuture(String requestId, CompletableFuture<UserRequest> future) {
    futureUserRequestMap.put(requestId, future);
  }

  @KafkaListener(
      topics = "${kafka.topics.avro.user.command}",
      groupId = "user-command-completable-group",
      containerFactory = "userCommandKafkaListenerContainerFactory",
      id = "user-command-completable")
  public void receive(UserCommand userCommand) {
    if (userCommand == null || userCommand.getCommandId() == null) {
      // do nothing
      log.warn("userCommand is null, ignoring");
      return;
    }
    CompletableFuture<UserCommand> future = futureUserCommandMap.remove(userCommand.getCommandId());
    if (future != null) {
      log.info("received userCommand: Id:[{}]->[completable]", userCommand.getCommandId());
      future.complete(userCommand);
    } else {
      log.warn("No userCommand future found for Id: [{}]", userCommand.getCommandId());
    }
  }

  @KafkaListener(
      topics = "${kafka.topics.avro.user.request}",
      groupId = "user-request-completable-group",
      containerFactory = "userRequestKafkaListenerContainerFactory",
      id = "user-request-completable")
  public void receive(UserRequest userRequest) {
    if (userRequest == null || userRequest.getRequestId() == null) {
      // do nothing
      log.warn("userRequest is null, ignoring");
      return;
    }
    CompletableFuture<UserRequest> future = futureUserRequestMap.remove(userRequest.getRequestId());
    if (future != null) {
      log.info("received userRequest: Id:[{}]->[completable]", userRequest.getRequestId());
      future.complete(userRequest);
    } else {
      log.warn("No userRequest future found for Id: [{}]", userRequest.getRequestId());
    }
  }
}
