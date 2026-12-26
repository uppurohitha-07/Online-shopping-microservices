package com.ecommerce.paymentservice.messaging;

import java.math.BigDecimal;
import java.time.Instant;

/** Message contract shared with Order Service. */
public record OrderPlacedEvent(
    Long orderId,
    Long userId,
    Long productId,
    Integer quantity,
    BigDecimal totalAmount,
    String status,
    Instant occurredAt
) { }
