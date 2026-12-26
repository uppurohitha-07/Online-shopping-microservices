# Local Setup

## Prerequisites
- JDK 21
- Apache Maven 3.9+
- MySQL Server 8
- RabbitMQ 3.x, or Docker Desktop for the supplied Compose stack
- Optional: MySQL Workbench and Postman

## Recommended: run the full stack with Docker Compose

Create a local .env file in the repository root containing:

    MYSQL_ROOT_PASSWORD=choose-a-local-password

Then run:

    docker compose up --build -d
    docker compose ps

API Gateway: http://localhost:8080
Eureka dashboard: http://localhost:8761
RabbitMQ Management: http://localhost:15672 (demo defaults guest / guest)

## Run services individually

Create productdb, userdb, orderdb and paymentdb by running database/all-databases.sql in MySQL. Start MySQL and RabbitMQ before the applications.

For each business service terminal, set DB_USERNAME, DB_PASSWORD. For Order and Payment services, also set RABBITMQ_HOST=localhost, RABBITMQ_PORT=5672, RABBITMQ_USERNAME=guest and RABBITMQ_PASSWORD=guest. Do not commit passwords to GitHub.

Start the services in separate terminals:
1. discovery-server: mvn spring-boot:run
2. product-service: mvn spring-boot:run
3. user-service: mvn spring-boot:run
4. order-service: mvn spring-boot:run
5. payment-service: mvn spring-boot:run
6. api-gateway: mvn spring-boot:run

## Resilience4j

Order Service uses separate circuit breakers named userService and productService. The sliding window is five calls, minimum number of calls is three, failure-rate threshold is 50%, and open-state wait duration is ten seconds. If downstream validation fails or the circuit is open, order creation returns HTTP 503 instead of saving an order with unverified data. A dedicated automated fault-injection test is not included.

## Asynchronous messaging

After an order is saved, Order Service publishes a JSON OrderPlacedEvent to RabbitMQ. Payment Service listens on the durable queue payment.order-placed.queue. To inspect consumption, run:

    docker compose logs payment-service

Look for the log message indicating that Payment Service received OrderPlacedEvent. This event is informational and does not initiate a payment; payments remain simulated through the Payment REST API.

## API and Postman

Gateway routes include GET/POST /api/products, GET/POST /api/users, GET/POST /api/orders and GET/POST /api/payments. Import postman/Online-Shopping-Microservices.postman_collection.json and use base URL http://localhost:8080. Use demo-only credentials.

## Demo limitations

Payment is simulated and no real provider is connected. User password handling is simplified and not production-safe. Order Service checks available quantity but does not reserve or decrement stock. RabbitMQ events are informational; an outbox/retry strategy is not included.
