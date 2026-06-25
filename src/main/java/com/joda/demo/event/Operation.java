package com.joda.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * { "operationId": "op-67890", "operationType": "CREATE", "entityType": "ORDER", "entityId":
 * "order-456", "performedBy": "customer-service", "timestamp": 1719302500000, "description":
 * "Created a new order" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Operation {
  private String operationId;
  private String operationType;
  private String entityType;
  private String entityId;
  private String performedBy;
  private Long timestamp;
  private String description;
}
