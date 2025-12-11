package com.example.order_orchestrator.outbox;


import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


@Component
public class OutboxHelper {

  private final ObjectMapper objectMapper = new ObjectMapper();

  public Outbox createOutboxEntry(
      String aggregateType,
      String aggregateId,
      String eventType,
      String topic,
      Object payload) {

    Outbox outbox = new Outbox();
    outbox.setAggregateType(aggregateType);
    outbox.setAggregateId(aggregateId);
    outbox.setEventType(eventType);
    outbox.setTopic(topic);

    try {
      outbox.setPayload(objectMapper.writeValueAsString(payload));
    } catch (Exception e) {
      throw new RuntimeException("Failed to serialize payload", e);
    }

    outbox.setStatus("PENDING");
    outbox.setCreatedAt(LocalDateTime.now());
    outbox.setProcessedAt(null);

    return outbox;
  }
}
