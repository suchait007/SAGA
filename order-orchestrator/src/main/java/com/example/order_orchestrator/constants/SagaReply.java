package com.example.order_orchestrator.constants;

public class SagaReply {

  // Payment Replies
  public static final String PAYMENT_SUCCESS = "PAYMENT_SUCCESS";
  public static final String PAYMENT_FAILED = "PAYMENT_FAILED";
  public static final String REFUND_SUCCESS = "REFUND_SUCCESS";
  public static final String REFUND_FAILED = "REFUND_FAILED";

  // Restaurant Replies
  public static final String ORDER_ACCEPTED = "ORDER_ACCEPTED";
  public static final String ORDER_REJECTED = "ORDER_REJECTED";
  public static final String CANCEL_SUCCESS = "CANCEL_SUCCESS";
  public static final String CANCEL_FAILED = "CANCEL_FAILED";

  // Delivery Replies
  public static final String DRIVER_ASSIGNED = "DRIVER_ASSIGNED";
  public static final String NO_DRIVER_AVAILABLE = "NO_DRIVER_AVAILABLE";
  public static final String DELIVERY_CANCELLED = "DELIVERY_CANCELLED";

  private SagaReply() {
    // Private constructor to prevent instantiation
  }
}
