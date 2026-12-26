package com.ecommerce.paymentservice.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {
    private static final Logger log = LoggerFactory.getLogger(OrderEventListener.class);

    @RabbitListener(queues = RabbitMessagingConfig.ORDER_QUEUE)
    public void onOrderPlaced(OrderPlacedEvent event) {
        log.info("Payment Service received asynchronous OrderPlacedEvent: orderId={}, amount={}, status={}, occurredAt={}",
            event.orderId(), event.totalAmount(), event.status(), event.occurredAt());
        // This event is informational only; payment remains a separate simulated API operation.
    }
}
