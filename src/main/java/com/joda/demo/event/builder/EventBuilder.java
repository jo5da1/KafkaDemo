package com.joda.demo.event.builder;

import com.joda.demo.event.Action;
import com.joda.demo.event.Activity;
import com.joda.demo.event.Command;
import com.joda.demo.event.Notification;
import com.joda.demo.event.Operation;
import com.joda.demo.event.Request;
import java.time.Instant;

public class EventBuilder {

  public static Action getAction() {

    // { "actionId": "ACT-1001", "actionType": "CREATE", "entityType": "USER", "entityId": "123",
    // "performedBy": "admin", "timestamp": 1750580000000, "description": "Created new user account"
    // }
    Action event = new Action();
    event.setActionId("ACT-1001");
    event.setActionType("CREATE");
    event.setEntityType("USER");
    event.setEntityId("123");
    event.setPerformedBy("admin");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setDescription("Created new user account");
    return event;
  }

  public static Activity getActivity() {
    // { "activityId": "A-2001", "userId": "123", "activityType": "LOGIN", "resource": "/dashboard",
    // "ipAddress": "192.168.1.10", "timestamp": 1750580000000, "status": "SUCCESS" }

    Activity event = new Activity();
    event.setActivityId("A-2001");
    event.setUserId("123");
    event.setActivityType("LOGIN");
    event.setResource("/dashboard");
    event.setIpAddress("192.168.1.10");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setStatus("SUCCESS");
    return event;
  }

  public static Command getCommand() {

    // { "commandId": "CMD-3001", "commandType": "CREATE_ORDER", "targetId": "ORDER-1",
    // "requestedBy": "user-123", "timestamp": 1750580000000, "correlationId": "REQ-999" }

    Command event = new Command();
    event.setCommandId("CMD-3001");
    event.setCommandType("CREATE_ORDER");
    event.setTargetId("ORDER-1");
    event.setRequestedBy("user-123");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setCorrelationId("REQ-999");
    return event;
  }

  public static Operation getOperation() {

    // { "operationId": "op-67890", "operationType": "CREATE", "entityType": "ORDER", "entityId":
    // "order-456", "performedBy": "customer-service", "timestamp": 1719302500000, "description":
    // "Created a new order" }

    Operation event = new Operation();
    event.setOperationId("op-67890");
    event.setOperationType("CREATE");
    event.setEntityId("ORDER");
    event.setEntityId("order-456");
    event.setPerformedBy("customer-service");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setDescription("Created a new order");
    return event;
  }

  public static Notification getNotification() {

    // { "notificationId": "NOT-4001", "recipientId": "123", "title": "Order Shipped", "message":
    // "Your order has been shipped.", "channel": "EMAIL", "priority": "HIGH", "timestamp":
    // 1750580000000, "read": false }

    Notification event = new Notification();
    event.setNotificationId("NOT-4001");
    event.setRecipientId("123");
    event.setTitle("Order Shipped");
    event.setMessage("Your order has been shipped.");
    event.setChannel("EMAIL");
    event.setPriority("HIGH");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setRead(false);
    return event;
  }

  public static Request getRequest() {

    // { "requestId": "REQ-5001", "requestType": "GET_USER", "sourceService": "order-service",
    // "targetService": "user-service", "timestamp": 1750580000000, "correlationId": "CORR-123",
    // "status": "PENDING" }

    Request event = new Request();
    event.setRequestId("REQ-5001");
    event.setRequestType("GET_USER");
    event.setSourceService("order-service");
    event.setTargetService("user-service");
    event.setTimestamp(Instant.now().getEpochSecond());
    event.setCorrelationId("CORR-123");
    event.setStatus("PENDING");
    return event;
  }
}
