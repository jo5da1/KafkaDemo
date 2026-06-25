package com.joda.demo.controller;

import com.joda.demo.event.Command;
import com.joda.demo.event.Request;
import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import com.joda.demo.event.builder.AvroEventBuilder;
import com.joda.demo.service.AvroEventService;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping(path = "/demo/send/avro/completable")
@AllArgsConstructor
public class AvroCompletableDemoController {

  private AvroEventService eventAvroService;

  // Serialization Error
  @PostMapping(value = "/user-command-error")
  public CompletableFuture<UserCommand> sendUserCommandError() {
    log.info("Endpoint: [/demo/send/avro/completable/user-command]");
    CompletableFuture<UserCommand> future = new CompletableFuture<>();
    eventAvroService.send(future, AvroEventBuilder.getUserCommand());
    return future;
  }

  @PostMapping(value = "/user-command")
  public CompletableFuture<Command> sendUserCommand() {
    log.info("Endpoint: [/demo/send/avro/completable/user-command]");
    CompletableFuture<UserCommand> avroFuture =
        eventAvroService.send(AvroEventBuilder.getUserCommand());
    return avroFuture.thenApply(AvroEventBuilder::getCommand);
  }

  // Serialization Error
  @PostMapping(value = "/user-request-error")
  public CompletableFuture<UserRequest> sendUserRequestError() {
    log.info("Endpoint: [/demo/send/avro/completable/user-request-error]");
    CompletableFuture<UserRequest> future = new CompletableFuture<>();
    eventAvroService.send(future, AvroEventBuilder.getUserRequest());
    return future;
  }

  @PostMapping(value = "/user-request")
  public CompletableFuture<Request> sendUserRequest() {
    log.info("Endpoint: [/demo/send/avro/completable/user-request]");
    CompletableFuture<Request> future = new CompletableFuture<>();
    eventAvroService.sendOne(future, AvroEventBuilder.getUserRequest());
    return future;
  }
}
