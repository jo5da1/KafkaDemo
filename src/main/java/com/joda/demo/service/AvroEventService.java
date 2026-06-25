package com.joda.demo.service;

import com.joda.demo.event.Request;
import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import com.joda.demo.event.builder.AvroEventBuilder;
import com.joda.demo.kafka.consumer.AvroCompletableEventConsumer;
import com.joda.demo.kafka.producer.AvroEventProducer;
import java.util.concurrent.CompletableFuture;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@AllArgsConstructor
public class AvroEventService {

  private AvroEventProducer avroEventProducer;
  private AvroCompletableEventConsumer avroEventCompletableConsumer;

  public void send(CompletableFuture<UserCommand> future, UserCommand userCommand) {
    avroEventCompletableConsumer.registerUserCommandFuture(userCommand.getCommandId(), future);
    avroEventProducer.send(userCommand);
  }

  public void send(CompletableFuture<UserRequest> future, UserRequest userRequest) {
    avroEventCompletableConsumer.registerUserRequestFuture(userRequest.getRequestId(), future);
    avroEventProducer.send(userRequest);
  }

  public void sendOne(CompletableFuture<Request> future, UserRequest userRequest) {
    CompletableFuture<UserRequest> avroFuture = new CompletableFuture<>();
    avroFuture.thenAccept(avro -> future.complete(AvroEventBuilder.getRequest(userRequest)));

    avroEventCompletableConsumer.registerUserRequestFuture(userRequest.getRequestId(), avroFuture);
    avroEventProducer.send(userRequest);
  }

  public CompletableFuture<UserCommand> send(UserCommand userCommand) {
    CompletableFuture<UserCommand> avroFuture = new CompletableFuture<>();

    avroEventCompletableConsumer.registerUserCommandFuture(userCommand.getCommandId(), avroFuture);
    avroEventProducer.send(userCommand);
    return avroFuture;
  }
}
