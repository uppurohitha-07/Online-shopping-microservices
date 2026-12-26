# API Testing Report

**Project:** Online Shopping Application using Spring Boot Microservices  
**Verification date:** 26 December 2026  
**Entry point:** API Gateway at `http://localhost:8080`

## Verified API requests

The following GET requests were sent using the Postman Lightweight API Client and returned the expected JSON response:

| Test | Request | Expected result | Observed result |
|---|---|---|---|
| List products | `GET /api/products` | Product list | Product details returned |
| List users | `GET /api/users` | User list | Registered user returned |
| List orders | `GET /api/orders` | Order list | Order ID 1, status `PLACED` returned |
| List payments | `GET /api/payments` | Payment list | Payment ID 1, status `SUCCESS` returned |
| Find payment by order | `GET /api/payments/order/1` | Payment for order 1 | Payment record with status `SUCCESS` returned |

The repository now also includes User update (`PUT /api/users/{id}`) and Payment lookup by ID (`GET /api/payments/{id}`). Their automated Postman checks are included in the updated collection; they are pending the latest GitHub Actions run and are not represented as manually verified here.

## Previously verified application flow

The local application flow was also exercised through the API Gateway:

- Product creation and retrieval succeeded.
- User registration and retrieval succeeded.
- Order placement succeeded and returned status `PLACED`.
- Simulated payment succeeded and returned status `SUCCESS`.
- Payment lookup by order ID returned the corresponding payment record.

## Evidence

The repository folder `project-screenshots/` contains the application screenshots and the Postman payment lookup screenshot:

- `10-Postman-Payment-Testing.png`

## Automated Docker and integration validation

GitHub Actions run [51942826981](https://github.com/uppurohitha-07/Online-shopping-microservices/actions/runs/51942826981) completed successfully on 26 December 2026:

- Docker Compose configuration validation passed.
- All six application Docker images built successfully.
- All services started in the CI environment.
- The API Gateway became available.
- The Postman collection ran through Newman and completed successfully.
- CI cleanup completed successfully.

This confirms the automated Docker-based integration workflow in GitHub Actions. It does not establish that Docker Compose was run locally on the user's machine.

## Additional implementation added to the repository

- User update endpoint: `PUT /api/users/{id}`.
- Payment lookup by ID: `GET /api/payments/{id}`.
- Order Service now uses OpenFeign with Eureka load balancing to verify the user and product exist, check available product quantity, and calculate the order total from the Product Service price.
- The updated Postman collection includes user-update and payment-by-ID requests, and its order flow now exercises the inter-service checks. These changes are pending the latest GitHub Actions results and are not yet claimed as passed.

## Verification boundaries and limitations

- The individual manual requests listed above were sent using the Postman Lightweight API Client.
- The Postman collection was executed automatically in CI using Newman; this is separate from using Postman's graphical Collection Runner.
- Docker Compose startup and integration were verified in GitHub Actions, not on the user's local machine.
- Payment is simulated; no real payment provider is connected.
- User password handling is simplified for this academic demonstration and is not suitable for production use.

This report records observed checks only and does not claim that unperformed tests have passed.
