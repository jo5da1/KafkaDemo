package com.joda.demo.controller;

import com.google.protobuf.Timestamp;
import com.joda.demo.event.proto.ActivityStatus;
import com.joda.demo.event.proto.ActivityType;
import com.joda.demo.event.proto.OperationType;
import com.joda.demo.event.proto.UserActivity;
import com.joda.demo.event.proto.UserOperation;
import com.joda.demo.kafka.producer.ProtoEventProducer;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequestMapping(path = "/demo/send/proto")
@AllArgsConstructor
public class ProtoDemoController {

  private ProtoEventProducer protoEventProducer;

  @PostMapping(value = "/user-activity")
  public String sendUserActivity() {
    log.info("Endpoint: [/demo/send/proto/user-activity]");

    // { "activityId": "A-2001", "userId": "123", "activityType": "LOGIN", "resource": "/dashboard",
    // "ipAddress": "192.168.1.10", "timestamp": 1750580000000, "status": "SUCCESS" }

    UserActivity event =
        UserActivity.newBuilder()
            .setActivityId("A-2001")
            .setUserId("123")
            .setActivityType(ActivityType.LOGIN)
            .setResource("/dashboard")
            .setIpAddress("192.168.1.10")
            .setTimestamp(
                Timestamp.newBuilder()
                    .setSeconds(Instant.now().getEpochSecond())
                    .setNanos(Instant.now().getNano())
                    .build())
            .setStatus(ActivityStatus.SUCCESS)
            .build();

    protoEventProducer.send(event);
    return "OK";
  }

  @PostMapping(value = "/user-operation")
  public String sendOperation() {
    log.info("Endpoint: [/demo/send/proto/user-operation]");

    // { "operationId": "op-67890", "operationType": "CREATE", "entityType": "ORDER", "entityId":
    // "order-456", "performedBy": "customer-service", "timestamp": 1719302500000, "description":
    // "Created a new order" }

    UserOperation event =
        UserOperation.newBuilder()
            .setOperationId("op-67890")
            .setOperationType(OperationType.CREATE)
            .setEntityId("ORDER")
            .setEntityId("order-456")
            .setPerformedBy("customer-service")
            .setTimestamp(Instant.now().getEpochSecond())
            .setDescription("Created a new order")
            .build();

    protoEventProducer.send(event);
    return "OK";
  }
}
