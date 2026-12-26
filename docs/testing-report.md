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

## Automated Docker validation

GitHub Actions run 51941344120 completed successfully on 26 December 2026. The `docker compose config --quiet` validation passed, and `docker compose build` completed successfully for the six application images. This is a remote image-build check; it does not establish that the containers were started and exercised on the user's local machine.

## Verification boundaries

- The requests listed above were sent individually in the Postman Lightweight API Client.
- The full Postman collection has **not** been executed in the Collection Runner. The collection JSON is included under `postman/` for import into the full Postman application.
- Docker Compose startup has **not** yet been verified on the local machine.
- Payment is simulated; no real payment provider is connected.

This report records observed checks only and does not claim that unperformed tests have passed.
