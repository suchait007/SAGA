package com.example.payment_service.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


@Data
@Entity
@Table(name = "payments", schema = "saga_records")
public class Payment {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "id", length = 50)
  private String id;

  @Column(name = "saga_id", length = 50, nullable = false)
  private String sagaId;

  @Column(name = "order_id", length = 50, nullable = false)
  private String orderId;

  @Column(name = "customer_id", length = 50, nullable = false)
  private String customerId;

  @Column(name = "amount", precision = 10, scale = 2, nullable = false)
  private BigDecimal amount;

  @Column(name = "status", length = 50, nullable = false)
  private String status;

  @Column(name = "transaction_id", length = 50)
  private String transactionId;

  @Column(name = "payload", columnDefinition = "TEXT")
  private String payload;

  @CreationTimestamp
  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

  // Getters and Setters
}
