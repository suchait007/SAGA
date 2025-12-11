package com.example.payment_service.service;


import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.example.payment_service.constants.SagaReply;
import com.example.payment_service.dtos.SagaCommand;
import com.example.payment_service.dtos.SagaReplyMessage;
import com.example.payment_service.entities.Payment;
import com.example.payment_service.jpa.PaymentRepo;
import com.example.payment_service.outbox.Outbox;
import com.example.payment_service.outbox.OutboxHelper;
import com.example.payment_service.outbox.OutboxRepo;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

  private final PaymentRepo paymentRepo;
  private final OutboxHelper outboxHelper;
  private final OutboxRepo outboxRepo;

  @Transactional
  public void reservePayment(SagaCommand sagaCommand) {
    try {
      Map<String, Object> payload = sagaCommand.getPayload();

      Payment payment = new Payment();
      payment.setAmount(BigDecimal.valueOf(Long.valueOf(String.valueOf(payload.get("amount")))));
      payment.setOrderId(String.valueOf(payload.get("orderId")));
      payment.setSagaId(sagaCommand.getSagaId());
      payment.setCustomerId(String.valueOf(payload.get("customerId")));
      payment.setStatus("RESERVED");
      payment.setPayload(null);

      paymentRepo.save(payment);

      // Create reply command
      Map<String, Object> replyPayload = Map.of(
          "orderId", payload.get("orderId"),
          "transactionId", payment.getId()
      );

      SagaReplyMessage reply = new SagaReplyMessage();
      reply.setSagaId(sagaCommand.getSagaId());
      reply.setReplyType(SagaReply.PAYMENT_SUCCESS);
      reply.setPayload(replyPayload);

      Outbox outbox = outboxHelper.createOutboxEntry(
          "PAYMENT",
          String.valueOf(payload.get("orderId")),  // aggregateId = orderId
          SagaReply.PAYMENT_SUCCESS,
          "payment-replies",
          reply  // Send full reply object
      );

      outboxRepo.save(outbox);

      log.info("Payment reserved for: {}", sagaCommand.getSagaId());

    } catch (Exception e) {
      log.error("Payment failed for: {}", sagaCommand.getSagaId(), e);

      Map<String, Object> errorPayload = Map.of("error", e.getMessage());

      SagaReplyMessage failureReply = new SagaReplyMessage();
      failureReply.setSagaId(sagaCommand.getSagaId());
      failureReply.setReplyType(SagaReply.PAYMENT_FAILED);
      failureReply.setPayload(errorPayload);

      Outbox failureOutbox = outboxHelper.createOutboxEntry(
          "PAYMENT",
          sagaCommand.getSagaId(),  // Use sagaId when orderId not available
          SagaReply.PAYMENT_FAILED,
          "payment-replies",
          failureReply  // Send full reply object
      );

      outboxRepo.save(failureOutbox);
    }
  }

  public void refundPayment(SagaCommand sagaCommand) {
    log.info("Refund initiated for : {} ", sagaCommand.getSagaId());
  }
}