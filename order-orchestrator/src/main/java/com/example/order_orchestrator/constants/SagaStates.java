package com.example.order_orchestrator.constants;

public class SagaStates {

  // Forward Flow States
  public static final String SAGA_STARTED = "SAGA_STARTED";
  public static final String PAYMENT_PENDING = "PAYMENT_PENDING";
  public static final String PAYMENT_COMPLETED = "PAYMENT_COMPLETED";
  public static final String RESTAURANT_PENDING = "RESTAURANT_PENDING";
  public static final String RESTAURANT_CONFIRMED = "RESTAURANT_CONFIRMED";
  public static final String DELIVERY_PENDING = "DELIVERY_PENDING";
  public static final String DELIVERY_ASSIGNED = "DELIVERY_ASSIGNED";
  public static final String SAGA_COMPLETED = "SAGA_COMPLETED";

  // Failure & Compensation States
  public static final String SAGA_FAILED = "SAGA_FAILED";
  public static final String PAYMENT_REFUNDING = "PAYMENT_REFUNDING";
  public static final String PAYMENT_REFUNDED = "PAYMENT_REFUNDED";
  public static final String RESTAURANT_CANCELLING = "RESTAURANT_CANCELLING";
  public static final String RESTAURANT_CANCELLED = "RESTAURANT_CANCELLED";
  public static final String SAGA_COMPENSATED = "SAGA_COMPENSATED";

  private SagaStates() {
  }

}
