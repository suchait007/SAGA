package com.example.payment_service.dtos;


import lombok.Data;

@Data
public class DeliveryAddressDTO {

  private String street;
  private String city;
  private String state;
  private String zipCode;
  private String phone;
}
