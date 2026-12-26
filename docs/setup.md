# Local Setup

## Prerequisites
- JDK 21
- Apache Maven 3.9+
- MySQL Server 8
- Optional: MySQL Workbench and Postman

## Database
Run `database/all-databases.sql` in MySQL to create `productdb`, `userdb`, `orderdb`, and `paymentdb`. Alternatively, the JDBC URLs create databases if permitted by the MySQL account. Tables are created by JPA on service startup.

## Environment variables
For each business service terminal, set:
- `$env:DB_USERNAME="root"`
- `$env:DB_PASSWORD="your-local-mysql-password"`

For services using Eureka, the default URL is `http://localhost:8761/eureka`. Do not put personal passwords into GitHub files.

## Start order
Run each command in a separate VS Code terminal, from the named folder:
1. `discovery-server` – `mvn spring-boot:run`
2. `product-service` – `mvn spring-boot:run`
3. `user-service` – `mvn spring-boot:run`
4. `order-service` – `mvn spring-boot:run`
5. `payment-service` – `mvn spring-boot:run`
6. `api-gateway` – `mvn spring-boot:run`

Open http://localhost:8761 to see Eureka. Gateway listens on port 8080.

## API routes
- `GET/POST http://localhost:8080/api/products`
- `GET/POST http://localhost:8080/api/users`
- `GET/POST http://localhost:8080/api/orders`
- `GET/POST http://localhost:8080/api/payments`

The gateway routes by path and service discovery. Direct service ports are also available (8081–8084).

## Important demo limitations
- Payment service records a simulated SUCCESS; it does not contact a payment provider.
- User entity is a teaching example and does not implement secure password hashing/login. Do not use with real user credentials.
- Order creation stores the supplied user ID, product ID, quantity and total amount; production systems must validate these against the other services and calculate prices server-side.

## Testing
Product Service was built and run locally, and `GET /api/products` returned `[]` with the database connected. Build and test each new service and gateway locally before presenting the full application as complete.

## Verification status (26 Dec 2026)

- All six applications were built successfully with Java 21 and started locally.
- Eureka showed Product, User, Order, and Payment services registered.
- The four API Gateway GET endpoints returned successful responses.
- Product creation through the gateway succeeded, and the created product was retrieved afterward.
- User registration, order placement, payment simulation, full Postman collection execution, and Docker startup still require verification.
