package com.ecommerce.orderservice.messaging;

import com.ecommerce.orderservice.entity.CustomerOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class OrderEventPublisher {
    private static final Logger log = LoggerFactory.getLogger(OrderEventPublisher.class);
    private final RabbitTemplate rabbitTemplate;

    public OrderEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrderPlaced(CustomerOrder order) {
        OrderPlacedEvent event = new OrderPlacedEvent(
            order.getId(), order.getUserId(), order.getProductId(),
            order.getQuantity(), order.getTotalAmount(), order.getStatus(), Instant.now()
        );
        try {
            rabbitTemplate.convertAndSend(
                RabbitMessagingConfig.ORDER_EXCHANGE,
                RabbitMessagingConfig.ORDER_ROUTING_KEY,
                event
            );
            log.info("Published OrderPlacedEvent for orderId={}", order.getId());
        } catch (AmqpException ex) {
            // The persisted order remains valid even if the broker is temporarily unavailable.
            log.error("Could not publish OrderPlacedEvent for orderId={}", order.getId(), ex);
        }
    }
}
