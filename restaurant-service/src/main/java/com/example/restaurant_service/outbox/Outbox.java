package com.example.restaurant_service.outbox;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

import lombok.Data;

@Data
@Entity
@Table(name = "outbox", schema = "saga_records")
public class Outbox {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "id", length = 50)
  private String id;

  @Column(name = "aggregate_type", length = 100, nullable = false)
  private String aggregateType;

  @Column(name = "aggregate_id", length = 50, nullable = false)
  private String aggregateId;

  @Column(name = "event_type", length = 100, nullable = false)
  private String eventType;

  @Column(name = "topic", length = 100, nullable = false)
  private String topic;

  @Column(name = "payload", columnDefinition = "TEXT", nullable = false)
  private String payload;

  @Column(name = "status", length = 20)
  private String status = "PENDING";

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(name = "processed_at")
  private LocalDateTime processedAt;

}
