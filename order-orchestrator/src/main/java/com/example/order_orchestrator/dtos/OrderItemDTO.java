package com.example.order_orchestrator.dtos;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderItemDTO {

  private String itemId;
  private String name;
  private Integer quantity;
  private BigDecimal price;
}
