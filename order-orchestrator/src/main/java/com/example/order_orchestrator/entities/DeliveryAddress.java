package com.example.order_orchestrator.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.Data;


@Entity
@Data
@Table(name = "delivery_addresses", schema = "saga_records")
public class DeliveryAddress {

  @Id
  @GeneratedValue(generator = "UUID")
  @Column(name = "id", length = 500)
  private String id;

  @Column(name = "order_id", length = 50, nullable = false, unique = true)
  private String orderId;

  @Column(name = "street", length = 200, nullable = false)
  private String street;

  @Column(name = "city", length = 100, nullable = false)
  private String city;

  @Column(name = "state", length = 100)
  private String state;

  @Column(name = "zip_code", length = 20, nullable = false)
  private String zipCode;

  @Column(name = "phone", length = 20)
  private String phone;

}
