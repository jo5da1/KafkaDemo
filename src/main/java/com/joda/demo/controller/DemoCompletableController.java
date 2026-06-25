package com.joda.demo.controller;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
import com.joda.demo.event.builder.EventBuilder;
import com.joda.demo.service.EventService;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping(path = "/demo/send/completable")
@AllArgsConstructor
public class DemoCompletableController {

  private EventService eventService;

  @PostMapping(value = "/action")
  public CompletableFuture<Action> sendAction() {
    log.info("Endpoint: [/demo/send/completable/action]");
    CompletableFuture<Action> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getAction());
    return future;
  }

  @PostMapping(
      value = "/activity",
      consumes = MediaType.APPLICATION_JSON_VALUE,
      produces = MediaType.APPLICATION_JSON_VALUE)
  public CompletableFuture<Activity> sendActivity() {
    log.info("Endpoint: [/demo/send/completable/activity]");
    CompletableFuture<Activity> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getActivity());
    return future;
  }

  @PostMapping(value = "/command")
  public CompletableFuture<Command> sendCommand() {
    log.info("Endpoint: [/demo/send/completable/command]");
    CompletableFuture<Command> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getCommand());
    return future;
  }

  @PostMapping(value = "/operation")
  public CompletableFuture<Operation> sendOperation() {
    log.info("Endpoint: [/demo/send/completable/operation]");
    CompletableFuture<Operation> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getOperation());
    return future;
  }

  @PostMapping(value = "/notification")
  public CompletableFuture<Notification> sendNotification() {
    log.info("Endpoint: [/demo/send/completable/notification]");
    CompletableFuture<Notification> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getNotification());
    return future;
  }

  @PostMapping(value = "/request")
  public CompletableFuture<Request> sendRequest() {
    log.info("Endpoint: [/demo/send/completable/request]");
    CompletableFuture<Request> future = new CompletableFuture<>();
    eventService.send(future, EventBuilder.getRequest());
    return future;
  }
}
