package com.example.order_orchestrator.constants;

public class SagaCommands {

  // Payment Commands
  public static final String RESERVE_PAYMENT = "RESERVE_PAYMENT";
  public static final String REFUND_PAYMENT = "REFUND_PAYMENT";

  // Restaurant Commands
  public static final String CONFIRM_ORDER = "CONFIRM_ORDER";
  public static final String CANCEL_ORDER = "CANCEL_ORDER";

  // Delivery Commands
  public static final String ASSIGN_DRIVER = "ASSIGN_DRIVER";
  public static final String CANCEL_DELIVERY = "CANCEL_DELIVERY";

  private SagaCommands() {
    // Private constructor to prevent instantiation
  }

}
