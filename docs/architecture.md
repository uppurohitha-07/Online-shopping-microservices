# Microservices Architecture

## System architecture diagram

```mermaid
flowchart TB
    C[Client / Postman] --> G[API Gateway :8080]

    G --> PS[Product Service :8081]
    G --> US[User Service :8082]
    G --> OS[Order Service :8083]
    G --> PAS[Payment Service :8084]

    E[Eureka Discovery Server :8761]
    PS -. registers .-> E
    US -. registers .-> E
    OS -. registers .-> E
    PAS -. registers .-> E
    G -. service discovery .-> E

    PS --> PDB[(productdb)]
    US --> UDB[(userdb)]
    OS --> ODB[(orderdb)]
    PAS --> PAYDB[(paymentdb)]

    OS -->|OpenFeign user validation| US
    OS -->|OpenFeign product validation| PS
    OS -->|OrderPlacedEvent| R[(RabbitMQ)]
    R -->|payment.order-placed.queue| PAS
```

## Services and responsibilities

- **API Gateway (8080):** Single client entry point and routes requests to the business services.
- **Product Service (8081):** Product create, read, update and delete operations.
- **User Service (8082):** User registration and lookup.
- **Order Service (8083):** Validates users and products, calculates order amount, saves orders and publishes order events.
- **Payment Service (8084):** Provides simulated payment operations and consumes informational order events.
- **Eureka Discovery Server (8761):** Registry used by services for discovery.
- **MySQL:** Each business service connects to its own database.
- **RabbitMQ:** Carries order-placed events asynchronously from Order Service to Payment Service.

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
