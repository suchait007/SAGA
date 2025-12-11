package com.example.order_orchestrator.consumers;

import lombok.RequiredArgsConstructor;

import com.example.order_orchestrator.dtos.SagaReplyMessage;
import com.example.order_orchestrator.service.OrderSagaOrchestrator;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class SagaReplyConsumer {

  private final ObjectMapper objectMapper = new ObjectMapper();
  private final OrderSagaOrchestrator orchestrator;


  @KafkaListener(topics = "payment-replies", groupId = "order-orchestrator-group")
  public void consumePaymentReply(String message) {
    try {
      SagaReplyMessage reply = objectMapper.readValue(message, SagaReplyMessage.class);
      orchestrator.handlePaymentReply(reply);
    } catch (Exception e) {
      // Log and handle
    }
  }

  @KafkaListener(topics = "restaurant-replies", groupId = "order-orchestrator-group")
  public void consumeRestaurantReply(String message) {
    try {
      SagaReplyMessage reply = objectMapper.readValue(message, SagaReplyMessage.class);
      orchestrator.handleRestaurantReply(reply);
    } catch (Exception e) {
      // Log and handle
    }
  }

  @KafkaListener(topics = "delivery-replies", groupId = "order-orchestrator-group")
  public void consumeDeliveryReply(String message) {
    try {
      SagaReplyMessage reply = objectMapper.readValue(message, SagaReplyMessage.class);
      orchestrator.handleDeliveryReply(reply);
    } catch (Exception e) {
      // Log and handle
    }
  }
}
