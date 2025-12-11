package com.example.order_orchestrator.jpa;

import com.example.order_orchestrator.entities.DeliveryAddress;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeliveryAddressRepo extends JpaRepository<DeliveryAddress, String> {
}
