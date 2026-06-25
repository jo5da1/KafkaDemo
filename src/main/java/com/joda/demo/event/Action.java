package com.joda.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * { "actionId": "ACT-1001", "actionType": "CREATE", "entityType": "USER", "entityId": "123",
 * "performedBy": "admin", "timestamp": 1750580000000, "description": "Created new user account" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Action {

  private String actionId;
  private String actionType; // CREATE, UPDATE, DELETE
  private String entityType; // USER, ORDER, PRODUCT
  private String entityId;
  private String performedBy;
  private Long timestamp;
  private String description;
}
