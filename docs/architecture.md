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

**Verification note:** Product Service was locally built and its GET endpoint was confirmed to return `[]` with MySQL. The other services and end-to-end gateway routing remain to be built and tested locally.
