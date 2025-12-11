package com.example.order_orchestrator.service;


import jakarta.transaction.Transactional;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.example.order_orchestrator.constants.SagaCommands;
import com.example.order_orchestrator.constants.SagaStates;
import com.example.order_orchestrator.dtos.DeliveryAddressDTO;
import com.example.order_orchestrator.dtos.OrderItemDTO;
import com.example.order_orchestrator.dtos.OrderRequestDTO;
import com.example.order_orchestrator.dtos.OrderResponseDTO;
import com.example.order_orchestrator.dtos.SagaCommand;
import com.example.order_orchestrator.entities.DeliveryAddress;
import com.example.order_orchestrator.entities.Order;
import com.example.order_orchestrator.entities.OrderItem;
import com.example.order_orchestrator.entities.OrderSaga;
import com.example.order_orchestrator.outbox.Outbox;
import com.example.order_orchestrator.jpa.DeliveryAddressRepo;
import com.example.order_orchestrator.jpa.OrderItemRepo;
import com.example.order_orchestrator.jpa.OrderRepo;
import com.example.order_orchestrator.jpa.OrderSagaRepo;
import com.example.order_orchestrator.outbox.OutboxRepo;
import com.example.order_orchestrator.outbox.OutboxHelper;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

  private final OrderRepo orderRepo;
  private final DeliveryAddressRepo deliveryAddressRepo;
  private final OrderItemRepo orderItemRepo;
  private final OrderSagaRepo orderSagaRepo;
  private final OutboxHelper outboxHelper;

  private final OutboxRepo outboxRepo;

  @Transactional
  public OrderResponseDTO processOrder(OrderRequestDTO orderRequestDTO) {

    log.info("Order request received.");

    DeliveryAddressDTO deliveryAddressDTO = orderRequestDTO.getDeliveryAddress();
    List<OrderItemDTO> orderItemDTOList = orderRequestDTO.getItems();

    Order order = new Order();
    order.setCustomerId(orderRequestDTO.getCustomerId());
    order.setTotalAmount(orderRequestDTO.getTotalAmount());
    order.setRestaurantId(orderRequestDTO.getRestaurantId());
    order.setStatus("IN_PROGRESS");

    Order savedOrder = orderRepo.save(order);

    DeliveryAddress deliveryAddress = new DeliveryAddress();
    deliveryAddress.setOrderId(savedOrder.getOrderId());
    deliveryAddress.setCity(deliveryAddressDTO.getCity());
    deliveryAddress.setStreet(deliveryAddressDTO.getStreet());
    deliveryAddress.setState(deliveryAddressDTO.getState());
    deliveryAddress.setPhone(deliveryAddressDTO.getPhone());
    deliveryAddress.setZipCode(deliveryAddressDTO.getZipCode());
    deliveryAddress.setStreet(deliveryAddressDTO.getStreet());

    deliveryAddressRepo.save(deliveryAddress);
    List<OrderItem> orderItems = populateOrderItems(orderItemDTOList, savedOrder.getOrderId());
    orderItemRepo.saveAll(orderItems);

    OrderSaga orderSaga = new OrderSaga();
    orderSaga.setOrderId(savedOrder.getOrderId());
    orderSaga.setCurrentState(SagaStates.SAGA_STARTED);

    OrderSaga savedSaga = orderSagaRepo.save(orderSaga);

    Map<String, Object> payload = new HashMap<>();
    payload.put("orderId", savedOrder.getOrderId());
    payload.put("customerId", orderRequestDTO.getCustomerId());
    payload.put("amount", orderRequestDTO.getTotalAmount());

    SagaCommand sagaCommand = new SagaCommand();
    sagaCommand.setSagaId(savedSaga.getSagaId());
    sagaCommand.setCommandType(SagaCommands.RESERVE_PAYMENT);  // Changed from SagaStates.PAYMENT_PENDING
    sagaCommand.setPayload(payload);

    // Changed: Pass sagaCommand instead of payload
    Outbox outbox = outboxHelper.createOutboxEntry(
        "ORDER_SAGA",
        savedOrder.getOrderId(),
        SagaCommands.RESERVE_PAYMENT,
        "payment-commands",
        sagaCommand  // Pass complete command object
    );

    outboxRepo.save(outbox);

    OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
    orderResponseDTO.setOrderId(savedOrder.getOrderId());
    orderResponseDTO.setStatus("IN_PROGRESS");

    log.info("Order has been set for processing");

    return orderResponseDTO;
  }


  private List<OrderItem> populateOrderItems(List<OrderItemDTO> orderItemDTOs, String savedOrderId) {

    List<OrderItem> orderItems =
    orderItemDTOs.stream()
        .map(orderItemDTO -> populateOrderItem(orderItemDTO, savedOrderId))
        .toList();

    return orderItems;
  }

  private OrderItem populateOrderItem(OrderItemDTO orderItemDTO, String savedOrderId) {

    OrderItem orderItem = new OrderItem();
    orderItem.setItemName(orderItemDTO.getName());
    orderItem.setItemId(orderItemDTO.getItemId());
    orderItem.setQuantity(orderItemDTO.getQuantity());
    orderItem.setPrice(orderItemDTO.getPrice());
    orderItem.setOrderId(savedOrderId);

    return orderItem;
  }



}
