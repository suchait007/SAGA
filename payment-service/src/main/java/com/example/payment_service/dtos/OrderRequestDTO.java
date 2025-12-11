package com.example.payment_service.dtos;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;


@Data
public class OrderRequestDTO {

  private String customerId;
  private String restaurantId;
  private List<OrderItemDTO> items;
  private BigDecimal totalAmount;
  private DeliveryAddressDTO deliveryAddress;
}
