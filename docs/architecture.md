# Microservices Architecture

```mermaid
flowchart TD
 Client[Browser / Postman] --> Gateway[API Gateway :8080]
 Gateway --> User[User Service :8082]
 Gateway --> Product[Product Service :8081]
 Gateway --> Order[Order Service :8083]
 Gateway --> Payment[Payment Service :8084]
 User --> UserDB[(userdb)]
 Product --> ProductDB[(productdb)]
 Order --> OrderDB[(orderdb)]
 Payment --> PaymentDB[(paymentdb)]
 Eureka[Eureka Discovery Server :8761]
 Gateway -. discovery .-> Eureka
 User -. register .-> Eureka
 Product -. register .-> Eureka
 Order -. register .-> Eureka
 Payment -. register .-> Eureka
```

Each business service owns a separate database. The gateway routes REST requests to registered services. Payment is simulated for academic demonstration.

## Verification status (26 Dec 2026)

- All six applications were built successfully with Java 21 and started locally.
- Eureka showed the API Gateway plus Product, User, Order, and Payment services registered.
- Product and User endpoints were tested successfully through the API Gateway.
- An order was placed successfully through the gateway and returned status `PLACED`.
- A simulated payment was created successfully through the gateway and returned status `SUCCESS`.
- The imported Postman collection has not yet been executed end-to-end in Postman.
- Docker Compose startup has not yet been verified locally.


## Service-to-service communication

Order Service uses Spring Cloud OpenFeign with Eureka-backed load balancing to call User Service (`GET /api/users/{id}`) and Product Service (`GET /api/products/{id}`) before saving an order. It rejects missing users/products and insufficient available quantity, and calculates `totalAmount` from the current product price multiplied by the requested quantity rather than trusting the client-supplied total. Databases remain separate; no service shares another service's JPA entities or repositories.
