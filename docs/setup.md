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
- `GET/PUT/DELETE http://localhost:8080/api/users/{id}`
- `GET/POST http://localhost:8080/api/orders`
- `GET/POST http://localhost:8080/api/payments`
- `GET http://localhost:8080/api/payments/{id}`

The gateway routes by path and service discovery. Direct service ports are also available (8081–8084). Order Service uses OpenFeign and Eureka load balancing to validate the user and product with their owning services before creating an order. The order total is calculated from the Product Service's current price and requested quantity.

## Postman testing
Import `postman/Online-Shopping-Microservices.postman_collection.json` into Postman. Keep the default `baseUrl` as `http://localhost:8080`. For a linked demo flow, run:
1. Products → Create product
2. Users → Register user
3. Users → Update user (optional; run after Register user)
4. Orders → Place order
5. Payments → Simulate payment
6. Payments → Find payment by order ID
7. Payments → Get payment by ID

The collection saves the created product, user, and order IDs automatically for later requests. Use a demo-only email and password; never use a real password.

## Important demo limitations
- Payment service records a simulated SUCCESS; it does not contact a payment provider.
- User entity is a teaching example and does not implement secure password hashing/login. Do not use with real user credentials.
- Order Service validates the referenced user and product and calculates the amount using the Product Service price. It checks available quantity but does not reserve or decrement stock after order creation.

## Automated verification status (26 Dec 2026)

The latest workflows on the current `main` commit completed successfully:
- Maven Build run [51944342967](https://github.com/uppurohitha-07/Online-shopping-microservices/actions/runs/51944342967): all six service builds passed.
- Docker Compose Validation run [51944343037](https://github.com/uppurohitha-07/Online-shopping-microservices/actions/runs/51944343037): Compose validation, all six image builds, and the Newman integration test passed.

These results verify the automated workflow in GitHub Actions. They do not mean Docker Compose was run locally on the user's computer.
