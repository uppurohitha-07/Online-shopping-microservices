# Final Demonstration and Viva Guide

## Project title
Online Shopping Application using Spring Boot Microservices

## Demonstration sequence

1. Start the stack from the repository root:
   `docker compose up --build -d`
2. Check container health:
   `docker compose ps`
3. Open the Eureka dashboard at http://localhost:8761 and confirm that API-GATEWAY, PRODUCT-SERVICE, USER-SERVICE, ORDER-SERVICE and PAYMENT-SERVICE register.
4. Open RabbitMQ Management at http://localhost:15672. For the local demo configuration, the default credentials are guest/guest. Explain that RabbitMQ carries an informational order event.
5. Open Postman and import `postman/Online-Shopping-Microservices.postman_collection.json`. Use the Gateway base URL `http://localhost:8080`.
6. Demonstrate the sequence: create a product, register a user, place an order, simulate a payment, then list or retrieve the created records.
7. Show the GitHub Actions page and the successful Maven Build and Docker Compose Validation runs.
8. Show the evidence files in `screenshots/` and `project-screenshots/`.

## What each component does

- API Gateway (8080): common entry point for client requests.
- Product Service (8081): product management.
- User Service (8082): user registration and lookup.
- Order Service (8083): user/product validation, order persistence, circuit breakers and event publishing.
- Payment Service (8084): simulated payment API and asynchronous event consumer.
- Eureka (8761): service registration and discovery.
- MySQL: separate database for each business service.
- RabbitMQ (5672; management UI 15672): asynchronous messaging.

## Important technical explanations

**Why microservices?** The application separates product, user, order and payment responsibilities into independently runnable services.

**What does the API Gateway do?** It provides one client-facing endpoint and routes requests to the appropriate service.

**What is Eureka?** It is the service registry. Applications register their network locations so other services can discover them.

**Why OpenFeign?** Order Service uses declarative HTTP clients to validate users and products through their services.

**Why Resilience4j?** Circuit breakers prevent repeated calls to an unavailable downstream service. The configured circuit breakers protect user and product validation calls. A dedicated automated fault-injection test is not included.

**Why RabbitMQ?** It decouples the order publisher from the event consumer. Order Service publishes an OrderPlacedEvent and Payment Service consumes it asynchronously.

**Does the event make a payment?** No. It is informational only. Payment is performed separately through a simulated API.

**Why separate databases?** Each business service owns its own data, reducing direct database coupling between services.

## Honest limitations to disclose

- Payment is simulated; no real payment provider is integrated.
- The order event is informational and does not initiate payment.
- User password handling is simplified and is not production-safe; passwords must be hashed and never returned in API responses before real deployment.
- Order placement checks available product quantity but does not reserve or decrement stock.
- A transactional outbox and retry strategy are not implemented for event publishing.
- Dedicated circuit-breaker fault-injection tests are not included.

## Shutdown

From the repository root, run:

```bash
docker compose down
```

Do not use `docker compose down -v` unless you intentionally want to delete the local database volumes and their data.
