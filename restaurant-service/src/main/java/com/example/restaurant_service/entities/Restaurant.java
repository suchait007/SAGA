package com.example.restaurant_service.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import lombok.Data;

@Data
@Entity
@Table(name = "restaurants", schema = "saga_records")
public class Restaurant {

  @Id
  @Column(name = "id", length = 50)
  private String id;

  @Column(name = "saga_id", length = 50, nullable = false)
  private String sagaId;

  @Column(name = "order_id", length = 50, nullable = false)
  private String orderId;

  @Column(name = "restaurant_id", length = 50, nullable = false)
  private String restaurantId;

  @Column(name = "status", length = 50, nullable = false)
  private String status;

  @Column(name = "confirmation_id", length = 50)
  private String confirmationId;

  @Column(name = "payload", columnDefinition = "TEXT")
  private String payload;

  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  @PrePersist
  protected void onCreate() {
    createdAt = LocalDateTime.now();
    updatedAt = LocalDateTime.now();
    if (id == null) {
      id = java.util.UUID.randomUUID().toString();
    }
    if (confirmationId == null) {
      confirmationId = "CONF-" + java.util.UUID.randomUUID().toString().substring(0, 8);
    }
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = LocalDateTime.now();
  }

  // Getters and Setters
}