package com.example.order_orchestrator.jpa;

import com.example.order_orchestrator.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, String> {
}
