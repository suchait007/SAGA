package com.example.payment_service.dtos;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderItemDTO {

  private String itemId;
  private String name;
  private Integer quantity;
  private BigDecimal price;
}
