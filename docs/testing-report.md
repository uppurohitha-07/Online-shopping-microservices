# API and Integration Testing Report

## Implemented features

- Existing API flow: Product, User, Order and simulated Payment REST services.
- Resilience4j circuit breakers configured around Order Service calls to User Service and Product Service. The configured behavior returns HTTP 503 when downstream validation cannot be completed.
- RabbitMQ event flow: Order Service publishes OrderPlacedEvent after persisting an order; Payment Service consumes the event asynchronously and logs receipt.
- Docker Compose now includes RabbitMQ and waits for broker health before starting Order and Payment services.

## Automated verification

GitHub Actions workflows are triggered by pushes to main:
- Maven Build compiles all six Spring Boot applications with Java 21.
- Docker Compose Validation checks Compose configuration, builds application images, starts the services, runs the Postman collection using Newman, and checks Payment Service logs for asynchronous OrderPlacedEvent receipt.

The latest workflow run must complete successfully before claiming these new changes have passed CI. The workflow checks the normal order-to-event delivery path. It does not currently perform a dedicated fault-injection test to force a Resilience4j circuit open.

## Known limitations

- Payment is simulated; no real payment provider is connected.
- OrderPlacedEvent is informational and does not initiate payment processing.
- A transactional outbox/retry strategy is not implemented; if RabbitMQ is unavailable during publishing, the order remains saved and the publisher logs the failure.
- User password handling is simplified and is not suitable for production.
- Order Service checks available quantity but does not reserve or decrement stock.
- Docker Compose and CI verification do not establish that the stack was run locally on the user's laptop.
