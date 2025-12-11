package com.example.order_orchestrator.outbox;

import java.util.List;

import com.example.order_orchestrator.outbox.Outbox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OutboxRepo extends JpaRepository <Outbox, String> {

  List<Outbox> findTop100ByStatusOrderByCreatedAtAsc(String status);
}
