package com.example.order_orchestrator.dtos;


import java.util.Map;

import lombok.Data;

@Data
public class SagaReplyMessage
{

  private String sagaId;
  private String replyType;
  private Map<String,  Object> payload;
}
