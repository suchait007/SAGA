package com.example.restaurant_service.service;

import com.example.restaurant_service.constants.SagaReply;
import com.example.restaurant_service.dtos.SagaCommand;
import com.example.restaurant_service.dtos.SagaReplyMessage;
import com.example.restaurant_service.entities.Restaurant;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.example.restaurant_service.jpa.RestaurantRepo;
import com.example.restaurant_service.outbox.Outbox;
import com.example.restaurant_service.outbox.OutboxHelper;
import com.example.restaurant_service.outbox.OutboxRepo;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestaurantService {

  private final RestaurantRepo restaurantRepo;
  private final OutboxHelper outboxHelper;
  private final OutboxRepo outboxRepo;

  @Transactional
  public void confirmOrder(SagaCommand sagaCommand) {
    try {
      Map<String, Object> payload = sagaCommand.getPayload();

      Restaurant restaurant = new Restaurant();
      restaurant.setOrderId(String.valueOf(payload.get("orderId")));
      restaurant.setSagaId(sagaCommand.getSagaId());
      restaurant.setRestaurantId(String.valueOf(payload.getOrDefault("restaurantId", "default-restaurant")));
      restaurant.setStatus("CONFIRMED");
      restaurant.setPayload(null);

      Restaurant saved = restaurantRepo.save(restaurant);

      Map<String, Object> replyPayload = Map.of(
          "orderId", payload.get("orderId"),
          "confirmationId", saved.getConfirmationId()
      );

      SagaReplyMessage reply = new SagaReplyMessage();
      reply.setSagaId(sagaCommand.getSagaId());
      reply.setReplyType(SagaReply.ORDER_ACCEPTED);
      reply.setPayload(replyPayload);

      Outbox outbox = outboxHelper.createOutboxEntry(
          "RESTAURANT",
          String.valueOf(payload.get("orderId")),
          SagaReply.ORDER_ACCEPTED,
          "restaurant-replies",
          reply
      );

      outboxRepo.save(outbox);

      log.info("Order confirmed for: {}", sagaCommand.getSagaId());

    } catch (Exception e) {
      log.error("Order confirmation failed for: {}", sagaCommand.getSagaId(), e);

      Map<String, Object> errorPayload = Map.of("error", e.getMessage());

      SagaReplyMessage failureReply = new SagaReplyMessage();
      failureReply.setSagaId(sagaCommand.getSagaId());
      failureReply.setReplyType(SagaReply.ORDER_REJECTED);
      failureReply.setPayload(errorPayload);

      Outbox failureOutbox = outboxHelper.createOutboxEntry(
          "RESTAURANT",
          sagaCommand.getSagaId(),
          SagaReply.ORDER_REJECTED,
          "restaurant-replies",
          failureReply
      );

      outboxRepo.save(failureOutbox);
    }
  }

  @Transactional
  public void cancelOrder(SagaCommand sagaCommand) {
    try {
      Map<String, Object> payload = sagaCommand.getPayload();

      Restaurant restaurant = new Restaurant();
      restaurant.setOrderId(String.valueOf(payload.get("orderId")));
      restaurant.setSagaId(sagaCommand.getSagaId());
      restaurant.setRestaurantId(String.valueOf(payload.getOrDefault("restaurantId", "default-restaurant")));
      restaurant.setStatus("CANCELLED");
      restaurant.setPayload(null);

      restaurantRepo.save(restaurant);

      Map<String, Object> replyPayload = Map.of("orderId", payload.get("orderId"));

      SagaReplyMessage reply = new SagaReplyMessage();
      reply.setSagaId(sagaCommand.getSagaId());
      reply.setReplyType(SagaReply.CANCEL_SUCCESS);
      reply.setPayload(replyPayload);

      Outbox outbox = outboxHelper.createOutboxEntry(
          "RESTAURANT",
          String.valueOf(payload.get("orderId")),
          SagaReply.CANCEL_SUCCESS,
          "restaurant-replies",
          reply
      );

      outboxRepo.save(outbox);

      log.info("Order cancelled for: {}", sagaCommand.getSagaId());

    } catch (Exception e) {
      log.error("Order cancellation failed for: {}", sagaCommand.getSagaId(), e);

      Map<String, Object> errorPayload = Map.of("error", e.getMessage());

      SagaReplyMessage failureReply = new SagaReplyMessage();
      failureReply.setSagaId(sagaCommand.getSagaId());
      failureReply.setReplyType(SagaReply.CANCEL_FAILED);
      failureReply.setPayload(errorPayload);

      Outbox failureOutbox = outboxHelper.createOutboxEntry(
          "RESTAURANT",
          sagaCommand.getSagaId(),
          SagaReply.CANCEL_FAILED,
          "restaurant-replies",
          failureReply
      );

      outboxRepo.save(failureOutbox);
    }
  }
}