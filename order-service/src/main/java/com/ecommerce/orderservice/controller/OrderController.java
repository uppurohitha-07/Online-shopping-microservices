package com.ecommerce.orderservice.controller;

import com.ecommerce.orderservice.client.ProductClient;
import com.ecommerce.orderservice.client.UserClient;
import com.ecommerce.orderservice.dto.ProductResponse;
import com.ecommerce.orderservice.entity.CustomerOrder;
import com.ecommerce.orderservice.messaging.OrderEventPublisher;
import com.ecommerce.orderservice.repository.OrderRepository;
import feign.FeignException;
import jakarta.validation.Valid;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {
    private final OrderRepository repository;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;
    private final OrderEventPublisher eventPublisher;

    public OrderController(OrderRepository repository, UserClient userClient,
                           ProductClient productClient,
                           CircuitBreakerFactory<?, ?> circuitBreakerFactory,
                           OrderEventPublisher eventPublisher) {
        this.repository = repository;
        this.userClient = userClient;
        this.productClient = productClient;
        this.circuitBreakerFactory = circuitBreakerFactory;
        this.eventPublisher = eventPublisher;
    }

    @PostMapping
    public CustomerOrder place(@Valid @RequestBody CustomerOrder order) {
        try {
            circuitBreakerFactory.create("userService").run(
                () -> userClient.getUser(order.getUserId()),
                error -> { throw serviceUnavailable("User Service is unavailable", error); }
            );
            ProductResponse product = circuitBreakerFactory.create("productService").run(
                () -> productClient.getProduct(order.getProductId()),
                error -> { throw serviceUnavailable("Product Service is unavailable", error); }
            );
            if (product == null) {
                throw serviceUnavailable("Product Service did not return a product", null);
            }
            if (product.quantity() == null || product.quantity() < order.getQuantity()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Insufficient product stock");
            }
            order.setTotalAmount(product.price().multiply(BigDecimal.valueOf(order.getQuantity())));
        } catch (FeignException.NotFound ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User or product not found");
        } catch (FeignException ex) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                "Unable to validate user or product with the related service");
        }

        order.setStatus("PLACED");
        CustomerOrder saved = repository.save(order);
        eventPublisher.publishOrderPlaced(saved);
        return saved;
    }

    private ResponseStatusException serviceUnavailable(String message, Throwable cause) {
        return new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, message, cause);
    }

    @GetMapping
    public List<CustomerOrder> all() { return repository.findAll(); }

    @GetMapping("/{id}")
    public CustomerOrder get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(
            () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order not found"));
    }

    @GetMapping("/user/{userId}")
    public List<CustomerOrder> byUser(@PathVariable Long userId) {
        return repository.findByUserId(userId);
    }

    @PutMapping("/{id}/status")
    public CustomerOrder status(@PathVariable Long id, @RequestParam String value) {
        CustomerOrder order = get(id);
        order.setStatus(value.toUpperCase());
        return repository.save(order);
    }
}