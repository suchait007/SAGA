package com.example.restaurant_service.outbox;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxRepo extends JpaRepository <Outbox, String> {

  List<Outbox> findTop100ByStatusOrderByCreatedAtAsc(String status);
}
