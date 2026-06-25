package com.joda.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * { "activityId": "A-2001", "userId": "123", "activityType": "LOGIN", "resource": "/dashboard",
 * "ipAddress": "192.168.1.10", "timestamp": 1750580000000, "status": "SUCCESS" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Activity {
  // user or system activity
  private String activityId;
  private String userId;
  private String activityType; // LOGIN, LOGOUT, VIEW_PAGE
  private String resource;
  private String ipAddress;
  private Long timestamp;
  private String status;
}
