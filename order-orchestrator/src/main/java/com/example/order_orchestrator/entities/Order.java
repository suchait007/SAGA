package com.example.order_orchestrator.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "orders", schema = "saga_records")
@Data
public class Order {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "order_id", length = 500)
  private String orderId;

  @Column(name = "customer_id", length = 50, nullable = false)
  private String customerId;

  @Column(name = "restaurant_id", length = 50)
  private String restaurantId;

  @Column(name = "total_amount", precision = 10, scale = 2, nullable = false)
  private BigDecimal totalAmount;

  @Column(name = "status", length = 50, nullable = false)
  private String status;

  @CreationTimestamp
  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

}
