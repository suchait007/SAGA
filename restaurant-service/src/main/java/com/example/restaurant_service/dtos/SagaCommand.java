package com.example.restaurant_service.dtos;


import java.util.Map;

import lombok.Data;

@Data
public class SagaCommand {

  private String sagaId;
  private String commandType;
  private Map<String, Object> payload;
}
