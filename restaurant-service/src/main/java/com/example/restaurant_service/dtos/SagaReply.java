package com.example.restaurant_service.dtos;


import java.util.Map;

import lombok.Data;

@Data
public class SagaReply {

  private String sagaId;
  private String status;
  private String message;
  private Map<String,  Object> data;
}
