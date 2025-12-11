package com.example.payment_service.dtos;

import lombok.Data;

@Data
public class OrderResponseDTO {

  private String orderId;
  private String status;
}
