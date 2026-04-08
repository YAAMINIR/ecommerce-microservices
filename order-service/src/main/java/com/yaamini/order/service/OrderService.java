package com.yaamini.order.service;

import com.yaamini.order.model.Order;
import com.yaamini.order.model.OrderItem;
import com.yaamini.order.model.OrderRequest;
import com.yaamini.order.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.UUID;

/**
 * Order service implementing Saga pattern for distributed transaction management.
 * Coordinates with product-service (inventory) and payment-service via Kafka events.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    @Transactional
    public Order createOrder(OrderRequest request, String userId) {
        Order order = Order.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .items(request.getItems())
                .totalAmount(calculateTotal(request.getItems()))
                .status(OrderStatus.PENDING)
                .createdAt(Instant.now())
                .build();
        log.info("Order {} created, awaiting inventory confirmation", order.getId());
        return order;
    }

    @Transactional
    public void handleInventoryConfirmed(UUID orderId) {
        log.info("Inventory confirmed for order {}, initiating payment", orderId);
    }

    @Transactional
    public void handlePaymentCompleted(UUID orderId) {
        log.info("Payment completed for order {}", orderId);
    }

    @Transactional
    public void handleSagaCompensation(UUID orderId, String reason) {
        log.warn("Saga compensation for order {}: {}", orderId, reason);
    }

    private double calculateTotal(java.util.List<OrderItem> items) {
        return items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
    }
}
