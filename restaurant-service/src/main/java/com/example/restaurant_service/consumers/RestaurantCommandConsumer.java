package com.example.restaurant_service.consumers;

import java.util.Map;

import com.example.restaurant_service.constants.SagaReply;
import com.example.restaurant_service.dtos.SagaCommand;
import com.example.restaurant_service.dtos.SagaReplyMessage;
import com.example.restaurant_service.outbox.Outbox;
import com.example.restaurant_service.outbox.OutboxHelper;
import com.example.restaurant_service.outbox.OutboxRepo;
import com.example.restaurant_service.service.RestaurantService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RestaurantCommandConsumer {

  private final RestaurantService restaurantService;
  private final OutboxHelper outboxHelper;
  private final OutboxRepo outboxRepo;
  private final ObjectMapper objectMapper = new ObjectMapper();

  @KafkaListener(topics = "restaurant-commands", groupId = "restaurant-service-group")
  public void consumeRestaurantCommand(String message) {

    log.info("Restaurant command received");
    SagaCommand command = null;

    try {
      command = objectMapper.readValue(message, SagaCommand.class);

      log.info("Command type: {}", command.getCommandType());

      if ("CONFIRM_ORDER".equals(command.getCommandType())) {
        restaurantService.confirmOrder(command);
      } else if ("CANCEL_ORDER".equals(command.getCommandType())) {
        restaurantService.cancelOrder(command);
      }

    } catch (Exception e) {
      Map<String, Object> errorPayload = Map.of("error", e.getMessage());

      SagaReplyMessage failureReply = new SagaReplyMessage();
      failureReply.setSagaId(command.getSagaId());
      failureReply.setReplyType(SagaReply.ORDER_REJECTED);
      failureReply.setPayload(errorPayload);

      Outbox failureOutbox = outboxHelper.createOutboxEntry(
          "RESTAURANT",
          command.getSagaId(),
          SagaReply.ORDER_REJECTED,
          "restaurant-replies",
          failureReply
      );

      outboxRepo.save(failureOutbox);
    }
  }
}
