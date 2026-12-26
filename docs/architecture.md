# Microservices Architecture

    Client -> API Gateway -> Product, User, Order and Payment services
    Product Service -> productdb
    User Service -> userdb
    Order Service -> orderdb
    Payment Service -> paymentdb
    All services register with Eureka Discovery Server.

Order Service uses Eureka-backed OpenFeign clients to validate users and products. Resilience4j circuit breakers protect both downstream calls. The configured sliding window is five calls, minimum calls is three, failure threshold is 50%, and open-state wait duration is ten seconds. If a downstream validation call fails or its circuit is open, order placement returns HTTP 503 rather than proceeding with unverified data.

## Asynchronous event flow

1. Order Service validates the user and product, calculates the amount, and saves the order.
2. It publishes an OrderPlacedEvent to the durable direct exchange shopping.order.events with routing key order.placed.
3. RabbitMQ routes the event to durable queue payment.order-placed.queue.
4. Payment Service consumes the event asynchronously and writes a receipt to its application log.

The event is informational; it does not initiate payment. Payment remains a separate simulated API operation. RabbitMQ is included in Docker Compose. If publishing fails, the order remains saved and the publisher logs the broker error. A transactional outbox and retry strategy are not included.

## Verification boundaries

The Maven workflow compiles all six services. Docker Compose validation builds the images and runs the API integration collection. The CI workflow also checks Payment Service logs for receipt of the asynchronous event. Circuit-breaker configuration and fallback handling are implemented, but a dedicated automated fault-injection test is not included.

Payment is simulated, no real provider is connected, and order placement does not reserve or decrement stock. User password handling is simplified for academic demonstration only.
