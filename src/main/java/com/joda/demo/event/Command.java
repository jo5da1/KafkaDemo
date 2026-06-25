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
 * { "commandId": "CMD-3001", "commandType": "CREATE_ORDER", "targetId": "ORDER-1", "requestedBy":
 * "user-123", "timestamp": 1750580000000, "correlationId": "REQ-999" }
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data
@Builder
public class Command {
  // instruction to do something
  private String commandId;
  private String commandType; // CREATE_ORDER
  private String targetId;
  private String requestedBy;
  private Long timestamp;
  private String correlationId;
  private Map<String, Object> payload;
}
