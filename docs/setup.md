# Local Setup

## Requirements
- JDK 21
- Maven (or use the Maven wrapper when added)
- MySQL 8
- Postman (for API testing)

## Product Service
1. Create the MySQL database by running `database/productdb.sql`.
2. Set environment variables if your MySQL credentials differ:
   - `DB_USERNAME` (defaults to `root`)
   - `DB_PASSWORD` (defaults to blank)
   - Optional `DB_URL`
3. Open a terminal in the `product-service` directory.
4. Run `mvn spring-boot:run`.
5. The API listens at `http://localhost:8081`.

## Product API
- POST `/api/products` – create a product
- GET `/api/products` – list products
- GET `/api/products/{id}` – get one product
- PUT `/api/products/{id}` – update a product
- DELETE `/api/products/{id}` – delete a product

The Product Service source has been committed, but it has not yet been built or tested in this repository environment. The remaining microservices are planned work.
