package com.example.order_orchestrator.jpa;

import com.example.order_orchestrator.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepo extends JpaRepository<OrderItem, String> {
}
