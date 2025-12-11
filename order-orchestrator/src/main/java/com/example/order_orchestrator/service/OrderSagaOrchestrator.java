package com.example.order_orchestrator.service;

import com.example.order_orchestrator.constants.SagaCommands;
import com.example.order_orchestrator.constants.SagaReply;
import com.example.order_orchestrator.constants.SagaStates;
import com.example.order_orchestrator.dtos.SagaReplyMessage;
import com.example.order_orchestrator.entities.OrderSaga;
import com.example.order_orchestrator.jpa.OrderSagaRepo;
import com.example.order_orchestrator.outbox.Outbox;
import com.example.order_orchestrator.outbox.OutboxHelper;
import com.example.order_orchestrator.outbox.OutboxRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class OrderSagaOrchestrator {

  private final OrderSagaRepo sagaRepository;
  private final OutboxRepo outboxRepository;
  private final OutboxHelper outboxHelper;
  

  @Transactional
  public void handlePaymentReply(SagaReplyMessage reply) {
    OrderSaga saga = sagaRepository.findById(reply.getSagaId())
        .orElseThrow(() -> new RuntimeException("Saga not found"));

    if (SagaReply.PAYMENT_SUCCESS.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.PAYMENT_COMPLETED);
      saga.setPaymentTxnId(String.valueOf(reply.getPayload().get("transactionId")));
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Send restaurant command
      sendRestaurantCommand(saga);

    } else if (SagaReply.PAYMENT_FAILED.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.SAGA_FAILED);
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Mark saga as compensated (nothing to rollback)
      saga.setCurrentState(SagaStates.SAGA_COMPENSATED);
      sagaRepository.save(saga);
    }
  }

  @Transactional
  public void handleRestaurantReply(SagaReplyMessage reply) {
    OrderSaga saga = sagaRepository.findById(reply.getSagaId())
        .orElseThrow(() -> new RuntimeException("Saga not found"));

    if (SagaReply.ORDER_ACCEPTED.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.RESTAURANT_CONFIRMED);
      saga.setRestaurantConfirmationId(String.valueOf(reply.getPayload().get("confirmationId")));
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Send delivery command
      sendDeliveryCommand(saga);

    } else if (SagaReply.ORDER_REJECTED.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.SAGA_FAILED);
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Start compensation - refund payment
      compensatePayment(saga);
    }
  }

  @Transactional
  public void handleDeliveryReply(SagaReplyMessage reply) {
    OrderSaga saga = sagaRepository.findById(reply.getSagaId())
        .orElseThrow(() -> new RuntimeException("Saga not found"));

    if (SagaReply.DRIVER_ASSIGNED.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.DELIVERY_ASSIGNED);
      saga.setDeliveryAssignmentId(String.valueOf(reply.getPayload().get("driverId")));
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Complete saga
      saga.setCurrentState(SagaStates.SAGA_COMPLETED);
      sagaRepository.save(saga);

    } else if (SagaReply.NO_DRIVER_AVAILABLE.equals(reply.getReplyType())) {
      saga.setCurrentState(SagaStates.SAGA_FAILED);
      saga.setUpdatedAt(LocalDateTime.now());
      sagaRepository.save(saga);

      // Start compensation - cancel restaurant then refund payment
      compensateRestaurant(saga);
    }
  }

  private void sendRestaurantCommand(OrderSaga saga) {
    saga.setCurrentState(SagaStates.RESTAURANT_PENDING);
    sagaRepository.save(saga);

    Map<String, Object> payload = Map.of(
        "orderId", saga.getOrderId(),
        "sagaId", saga.getSagaId()
    );

    Outbox outbox = outboxHelper.createOutboxEntry(
        "ORDER_SAGA",
        saga.getOrderId(),
        SagaCommands.CONFIRM_ORDER,
        "restaurant-commands",
        payload
    );

    outboxRepository.save(outbox);
  }

  private void sendDeliveryCommand(OrderSaga saga) {
    saga.setCurrentState(SagaStates.DELIVERY_PENDING);
    sagaRepository.save(saga);

    Map<String, Object> payload = Map.of(
        "orderId", saga.getOrderId(),
        "sagaId", saga.getSagaId()
    );

    Outbox outbox = outboxHelper.createOutboxEntry(
        "ORDER_SAGA",
        saga.getOrderId(),
        SagaCommands.ASSIGN_DRIVER,
        "delivery-commands",
        payload
    );

    outboxRepository.save(outbox);
  }

  private void compensatePayment(OrderSaga saga) {
    saga.setCurrentState(SagaStates.PAYMENT_REFUNDING);
    sagaRepository.save(saga);

    Map<String, Object> payload = Map.of(
        "orderId", saga.getOrderId(),
        "sagaId", saga.getSagaId(),
        "transactionId", saga.getPaymentTxnId()
    );

    Outbox outbox = outboxHelper.createOutboxEntry(
        "ORDER_SAGA",
        saga.getOrderId(),
        SagaCommands.REFUND_PAYMENT,
        "payment-commands",
        payload
    );

    outboxRepository.save(outbox);
  }

  private void compensateRestaurant(OrderSaga saga) {
    saga.setCurrentState(SagaStates.RESTAURANT_CANCELLING);
    sagaRepository.save(saga);

    Map<String, Object> payload = Map.of(
        "orderId", saga.getOrderId(),
        "sagaId", saga.getSagaId(),
        "confirmationId", saga.getRestaurantConfirmationId()
    );

    Outbox outbox = outboxHelper.createOutboxEntry(
        "ORDER_SAGA",
        saga.getOrderId(),
        SagaCommands.CANCEL_ORDER,
        "restaurant-commands",
        payload
    );

    outboxRepository.save(outbox);
  }
}
