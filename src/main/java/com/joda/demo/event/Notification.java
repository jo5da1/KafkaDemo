package com.joda.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * { "notificationId": "NOT-4001", "recipientId": "123", "title": "Order Shipped", "message": "Your
 * order has been shipped.", "channel": "EMAIL", "priority": "HIGH", "timestamp": 1750580000000,
 * "read": false }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Notification {
  // notifying another service
  private String notificationId;
  private String recipientId;
  private String title;
  private String message;
  private String channel; // EMAIL, SMS, PUSH
  private String priority; // LOW, MEDIUM, HIGH
  private Long timestamp;
  private Boolean read;
}
