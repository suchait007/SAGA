package com.example.payment_service.consumer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.example.payment_service.dtos.SagaCommand;
import com.example.payment_service.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;


@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentCommandConsumer {

  private final ObjectMapper objectMapper = new ObjectMapper();
  private final PaymentService paymentService;


  @KafkaListener(topics = "payment-commands", groupId = "payment-service-group")
  public void consumePaymentCommand(String message) {

    log.info("Saga command received");

    try {
      SagaCommand command = objectMapper.readValue(message, SagaCommand.class);

      if ("RESERVE_PAYMENT".equals(command.getCommandType())) {
        paymentService.reservePayment(command);
      } else if ("REFUND_PAYMENT".equals(command.getCommandType())) {
        paymentService.refundPayment(command);
      }

    } catch (Exception e) {
      log.error("Saga error happened");
    }
  }
}
