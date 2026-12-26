package com.ecommerce.orderservice.messaging;

import java.math.BigDecimal;
import java.time.Instant;

/** Event emitted after an order is successfully persisted. */
public record OrderPlacedEvent(
    Long orderId,
    Long userId,
    Long productId,
    Integer quantity,
    BigDecimal totalAmount,
    String status,
    Instant occurredAt
) { }
