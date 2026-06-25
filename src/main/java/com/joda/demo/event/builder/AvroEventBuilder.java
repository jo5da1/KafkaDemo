package com.joda.demo.event.builder;

import com.joda.demo.event.Command;
import com.joda.demo.event.Request;
import com.joda.demo.event.avro.UserCommand;
import com.joda.demo.event.avro.UserRequest;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;

public class AvroEventBuilder {

  public static UserCommand getUserCommand() {
    return UserCommand.newBuilder()
        .setCommandId("CMD-3001")
        .setCommandType("CREATE_ORDER")
        .setTargetId("ORDER-1")
        .setRequestedBy("user-123")
        .setTimestamp(Instant.now().getEpochSecond())
        .setCorrelationId("REQ-999")
        .setPayload(Map.of("k", "v"))
        .build();
  }

  public static Command getCommand(UserCommand userCommand) {
    return Command.builder()
        .commandId(userCommand.getCommandId())
        .commandType(userCommand.getCommandType())
        .targetId(userCommand.getTargetId())
        .requestedBy(userCommand.getRequestedBy())
        .timestamp(userCommand.getTimestamp())
        .correlationId(userCommand.getCorrelationId())
        .payload(
            userCommand.getPayload().entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)))
        .build();
  }

  public static UserRequest getUserRequest() {
    return UserRequest.newBuilder()
        .setRequestId("REQ-5001")
        .setRequestType("GET_USER")
        .setSourceService("order-service")
        .setTargetService("user-service")
        .setTimestamp(Instant.now().getEpochSecond())
        .setCorrelationId("CORR-123")
        .setStatus("PENDING")
        .setPayload(Map.of("k", "v"))
        .build();
  }

  public static Request getRequest(UserRequest userRequest) {
    return Request.builder()
        .requestId(userRequest.getRequestId())
        .requestType(userRequest.getRequestType())
        .sourceService(userRequest.getSourceService())
        .targetService(userRequest.getTargetService())
        .timestamp(userRequest.getTimestamp())
        .correlationId(userRequest.getCorrelationId())
        .status(userRequest.getStatus())
        .payload(
            userRequest.getPayload().entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)))
        .build();
  }
}
