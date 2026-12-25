# Microservices Architecture

Planned service layout:

```mermaid
flowchart TD
    Client[Web / Mobile Client] --> Gateway[API Gateway :8080]
    Gateway --> User[User Service :8082]
    Gateway --> Product[Product Service :8081]
    Gateway --> Order[Order Service :8083]
    Gateway --> Payment[Payment Service :8084]
    User --> UserDB[(userdb)]
    Product --> ProductDB[(productdb)]
    Order --> OrderDB[(orderdb)]
    Payment --> PaymentDB[(paymentdb)]
    Eureka[Eureka Discovery Server :8761]
    Gateway -. service discovery .-> Eureka
    User -. registration .-> Eureka
    Product -. registration .-> Eureka
    Order -. registration .-> Eureka
    Payment -. registration .-> Eureka
```

This is the target architecture. Services other than Product Service are planned and are not yet implemented.
