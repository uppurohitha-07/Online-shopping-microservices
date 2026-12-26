# Online Shopping Application using Spring Boot Microservices

A learning/demo project built with Java 21, Spring Boot 3.4.1, Spring Cloud 2024.0.0, MySQL 8, RabbitMQ and Maven.

## Services and ports

| Component | Port | Responsibility |
|---|---:|---|
| API Gateway | 8080 | Single entry point and routing |
| Product Service | 8081 | Product CRUD |
| User Service | 8082 | User registration and lookup |
| Order Service | 8083 | Order validation, Resilience4j circuit breakers and order-event publishing |
| Payment Service | 8084 | Simulated payment records and asynchronous order-event consumer |
| Eureka Discovery Server | 8761 | Service registration/discovery |
| MySQL | 3306 | Separate database per business service |
| RabbitMQ | 5672 | Asynchronous order-event broker |
| RabbitMQ Management | 15672 | Broker management UI |

## Implemented stages

- Four business microservices with separate MySQL databases.
- Eureka service discovery, API Gateway routing and OpenFeign inter-service calls.
- Resilience4j circuit breakers wrap Order Service calls to User Service and Product Service. Configured thresholds are in the Order Service application.properties. Failed or open-circuit downstream calls cause order placement to return HTTP 503.
- After an order is saved, Order Service publishes an OrderPlacedEvent to the durable RabbitMQ exchange shopping.order.events. Payment Service consumes it asynchronously from payment.order-placed.queue.
- Docker Compose starts MySQL, RabbitMQ and all six Spring Boot applications.

The order event is informational only; it does not initiate a payment. Payment remains a separate simulated API operation.

## Run with Docker Compose

Create a local .env file with MYSQL_ROOT_PASSWORD=your-local-password, then run:

    docker compose up --build -d
    docker compose ps

Open API Gateway at http://localhost:8080, Eureka at http://localhost:8761 and RabbitMQ Management at http://localhost:15672 (demo defaults guest/guest).

Stop with docker compose down. Do not commit local credentials.

## Documentation

- [Setup and run instructions](docs/setup.md)
- [Microservices architecture diagram and event flow](docs/architecture.md)
- [Database schema documentation](docs/database-schema.md)
- [Automated testing report and verification boundaries](docs/testing-report.md)
- [Final demonstration and viva guide](docs/final-demonstration-and-viva-guide.md)

## Demo limitations

Payment is simulated; no real provider is connected. The event received by Payment Service is informational. User password handling is simplified and is not suitable for production. Order Service checks available quantity but does not reserve or decrement stock. A transactional outbox and dedicated circuit-breaker fault-injection test are not included.
