package com.example.order_orchestrator.jpa;

import com.example.order_orchestrator.entities.OrderSaga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderSagaRepo extends JpaRepository<OrderSaga, String> {
}
