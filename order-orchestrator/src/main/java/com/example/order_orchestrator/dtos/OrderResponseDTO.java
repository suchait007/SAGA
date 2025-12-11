package com.example.order_orchestrator.dtos;

import lombok.Data;

@Data
public class OrderResponseDTO {

  private String orderId;
  private String status;
}
