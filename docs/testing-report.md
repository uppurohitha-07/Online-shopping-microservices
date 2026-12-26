# API Testing Report

**Project:** Online Shopping Application using Spring Boot Microservices  
**Verification date:** 26 December 2026  
**Entry point:** API Gateway at `http://localhost:8080`

## Verified API requests

The following requests were manually exercised through the API Gateway using the Postman Lightweight API Client and returned expected responses:

| Test | Request | Observed result |
|---|---|---|
| List products | `GET /api/products` | Product details returned |
| List users | `GET /api/users` | Registered user returned |
| List orders | `GET /api/orders` | Order record with status `PLACED` returned |
| List payments | `GET /api/payments` | Payment record with status `SUCCESS` returned |
| Find payment by order | `GET /api/payments/order/1` | Matching simulated payment returned |

The local application flow also included successful product creation and retrieval, user registration and retrieval, order placement, simulated payment, and payment lookup by order ID.

## Automated Docker and integration validation

The latest GitHub Actions workflows on the current `main` commit `ed21815eaadb67dee413125012fb666a664ded0d` completed successfully on 26 December 2026:

- [Maven Build run 51944342967](https://github.com/uppurohitha-07/Online-shopping-microservices/actions/runs/51944342967): all six service build jobs passed.
- [Docker Compose Validation run 51944343037](https://github.com/uppurohitha-07/Online-shopping-microservices/actions/runs/51944343037): Compose configuration validation passed, all six application images built, and the integration-test job passed.
- The integration workflow starts the services in CI and runs the Postman collection using Newman.

The updated Postman collection includes the user-update and payment-by-ID requests, and exercises the order service's inter-service checks. The successful integration-test job confirms the collection completed successfully in CI.

## Evidence

The repository folder `project-screenshots/` contains application and API evidence, including `10-Postman-Payment-Testing.png`.

## Implementation notes and limitations

- Order Service uses OpenFeign with Eureka load balancing to check that the referenced user and product exist, check available product quantity, and calculate the order total using the Product Service price.
- The project does not implement stock reservation or decrement inventory after an order.
- Payment is simulated; no real payment provider is connected.
- User password handling is simplified for this academic demonstration and is not suitable for production use.
- Docker Compose startup and automated integration were verified in GitHub Actions, not on the user's local machine.
- Manual API checks and automated CI checks are distinct; this report does not claim unperformed local tests.

