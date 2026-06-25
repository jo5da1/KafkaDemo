package com.joda.demo.event;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * { "requestId": "REQ-5001", "requestType": "GET_USER", "sourceService": "order-service",
 * "targetService": "user-service", "timestamp": 1750580000000, "correlationId": "CORR-123",
 * "status": "PENDING" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data
@Builder
public class Request {
  // request message
  private String requestId;
  private String requestType;
  private String sourceService;
  private String targetService;
  private Long timestamp;
  private String correlationId;
  private String status;
  private Map<String, Object> payload;
}
