package com.example.order_orchestrator.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

import lombok.Data;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Data
@Table(name = "order_saga", schema = "saga_records")
public class OrderSaga {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "saga_id", length = 500)
  private String sagaId;

  @Column(name = "order_id", length = 50, nullable = false)
  private String orderId;

  @Column(name = "current_state", length = 50, nullable = false)
  private String currentState;

  @Column(name = "payment_txn_id", length = 50)
  private String paymentTxnId;

  @Column(name = "restaurant_confirmation_id", length = 50)
  private String restaurantConfirmationId;

  @Column(name = "delivery_assignment_id", length = 50)
  private String deliveryAssignmentId;

  @CreationTimestamp
  @Column(name = "created_at")
  private LocalDateTime createdAt;

  @UpdateTimestamp
  @Column(name = "updated_at")
  private LocalDateTime updatedAt;

}
