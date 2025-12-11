package com.example.order_orchestrator.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

import lombok.Data;

@Entity
@Data
@Table(name = "order_items", schema = "saga_records")
public class OrderItem {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "id", length = 500)
  private String id;

  @Column(name = "order_id", length = 50, nullable = false)
  private String orderId;

  @Column(name = "item_id", length = 50, nullable = false)
  private String itemId;

  @Column(name = "item_name", length = 100, nullable = false)
  private String itemName;

  @Column(name = "quantity", nullable = false)
  private Integer quantity;

  @Column(name = "price", precision = 10, scale = 2, nullable = false)
  private BigDecimal price;

}
