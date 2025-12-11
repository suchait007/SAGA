package com.example.restaurant_service.outbox;

import java.time.LocalDateTime;
import java.util.List;

import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Component
public class OutboxScheduler {

  private final OutboxRepo outboxRepository;
  private final KafkaTemplate<String, String> kafkaTemplate;

  public OutboxScheduler(OutboxRepo outboxRepository,
                         KafkaTemplate<String, String> kafkaTemplate) {
    this.outboxRepository = outboxRepository;
    this.kafkaTemplate = kafkaTemplate;
  }

  @Scheduled(fixedDelay = 5000)
  @Transactional
  public void processOutbox() {
    List<Outbox> pendingEvents = outboxRepository
        .findTop100ByStatusOrderByCreatedAtAsc("PENDING");

    for (Outbox outbox : pendingEvents) {
      try {
        kafkaTemplate.send(outbox.getTopic(), outbox.getPayload());
        log.info("order command has been sent to : {} ", outbox.getTopic());

        outbox.setStatus("PROCESSED");
        outbox.setProcessedAt(LocalDateTime.now());
        outboxRepository.save(outbox);

      } catch (Exception e) {
        outbox.setStatus("FAILED");
        outboxRepository.save(outbox);
      }
    }
  }
}
