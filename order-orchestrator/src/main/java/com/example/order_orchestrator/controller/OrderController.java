package com.example.order_orchestrator.controller;

import lombok.RequiredArgsConstructor;

import com.example.order_orchestrator.dtos.OrderRequestDTO;
import com.example.order_orchestrator.dtos.OrderResponseDTO;
import com.example.order_orchestrator.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class OrderController {

  private final OrderService orderService;

  @PostMapping("/order")
  public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO orderRequestDTO) {
    return orderService.processOrder(orderRequestDTO);
  }
}
