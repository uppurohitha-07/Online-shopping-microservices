# Online Shopping Application using Spring Boot Microservices

A learning/demo project built with Java 21, Spring Boot 3.4.1, Spring Cloud 2024.0.0, MySQL 8 and Maven.

## Services and ports

| Component | Port | Responsibility |
|---|---:|---|
| API Gateway | 8080 | Single entry point and routing |
| Product Service | 8081 | Product CRUD |
| User Service | 8082 | User registration and lookup |
| Order Service | 8083 | Place orders after validating users/products through OpenFeign |
| Payment Service | 8084 | Simulated payment records |
| Eureka Discovery Server | 8761 | Service registration/discovery |
| MySQL | 3306 | Separate database per service |

## Repository structure

- `product-service/` – product REST API
- `user-service/` – user REST API
- `order-service/` – order REST API
- `payment-service/` – simulated payment REST API
- `discovery-server/` – Eureka server
- `api-gateway/` – Spring Cloud Gateway
- `database/` – SQL database setup scripts
- `postman/` – API request collection
- `docs/` – setup and architecture documentation

## Database setup

Run `database/all-databases.sql` in MySQL, or let each service create its database using its JDBC URL. Set `DB_USERNAME` and `DB_PASSWORD` in the local terminal/environment. Do not commit real credentials.

## Run locally

Open each service folder in a separate terminal. Start in this order:

1. MySQL Server
2. `discovery-server`: `mvn spring-boot:run`
3. `product-service`: `mvn spring-boot:run`
4. `user-service`: `mvn spring-boot:run`
5. `order-service`: `mvn spring-boot:run`
6. `payment-service`: `mvn spring-boot:run`
7. `api-gateway`: `mvn spring-boot:run`

For every service using MySQL, set `DB_PASSWORD` in that terminal before starting it. Each application has its own `application.properties`.

Eureka dashboard: http://localhost:8761  
Gateway product endpoint: http://localhost:8080/api/products

## REST endpoints

- Products: `/api/products` (GET, POST), `/api/products/{id}` (GET, PUT, DELETE)
- Users: `/api/users` (GET, POST), `/api/users/{id}` (GET, PUT, DELETE)
- Orders: `/api/orders` (GET, POST), `/api/orders/{id}` (GET), `/api/orders/user/{userId}` (GET), `/api/orders/{id}/status?value=SHIPPED` (PUT)
- Payments: `/api/payments` (GET, POST), `/api/payments/{id}` (GET), `/api/payments/order/{orderId}` (GET)

Payment is a simulated success response only. This is an academic demo, not a real payment integration. User password handling is also simplified for demonstration and must be replaced with secure password hashing and authentication before real use.

## Testing report

See [docs/testing-report.md](docs/testing-report.md) for the observed API checks, automated test results, evidence location, and verification boundaries.

## Verification status (26 Dec 2026)

- All six applications were built successfully with Java 21 and started locally.
- Eureka showed the API Gateway plus Product, User, Order, and Payment services registered.
- The four API Gateway GET endpoints returned successful responses.
- Product creation through the gateway succeeded, and the created product was retrieved afterward.
- User registration through the gateway succeeded, and the user list returned the created user.
- Order placement through the gateway succeeded with status `PLACED`; the order list returned the created order.
- Simulated payment through the gateway succeeded with status `SUCCESS`; payment lookup by order ID returned the payment record.
- GitHub Actions run 51942826981 successfully validated Docker Compose, built all six application images, started the services in CI, and ran the Postman collection with Newman successfully on 26 December 2026.
- This CI result does not establish that Docker Compose was run locally on the user's machine.

