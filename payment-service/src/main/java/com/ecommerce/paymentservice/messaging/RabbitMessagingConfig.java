package com.ecommerce.paymentservice.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMessagingConfig {
    public static final String ORDER_EXCHANGE = "shopping.order.events";
    public static final String ORDER_QUEUE = "payment.order-placed.queue";
    public static final String ORDER_ROUTING_KEY = "order.placed";

    @Bean
    DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE, true, false);
    }

    @Bean
    Queue paymentOrderQueue() {
        return QueueBuilder.durable(ORDER_QUEUE).build();
    }

    @Bean
    Binding paymentOrderBinding(Queue paymentOrderQueue, DirectExchange orderExchange) {
        return BindingBuilder.bind(paymentOrderQueue).to(orderExchange).with(ORDER_ROUTING_KEY);
    }

    @Bean
    MessageConverter jacksonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
