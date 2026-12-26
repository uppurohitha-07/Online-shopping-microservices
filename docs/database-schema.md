# Database Schema Documentation

The application uses four separate MySQL databases. Each business microservice owns its database and its JPA entity. The entity names and fields below are taken from the current Java source.

## Database creation

Run `database/all-databases.sql` to create the four databases:

- `productdb`
- `userdb`
- `orderdb`
- `paymentdb`

The Product Service also has an explicit table script at `database/productdb.sql`. The other service tables are created/updated by Spring Data JPA when the corresponding service starts, according to each service's JPA configuration.

## Tables and entity fields

| Database | Table / entity | Fields represented in the Java entity |
|---|---|---|
| `productdb` | `products` / `Product` | `id` (generated ID), `name`, `description`, `price` (decimal, precision 12 and scale 2), `quantity` |
| `userdb` | `users` / `User` | `id` (generated ID), `name`, `email` (unique), `password` |
| `orderdb` | `orders` / `CustomerOrder` | `id` (generated ID), `userId`, `productId`, `quantity`, `totalAmount`, `status`, `createdAt` |
| `paymentdb` | `payments` / `Payment` | `id` (generated ID), `orderId`, `amount`, `status`, `method`, `createdAt` |

## Notes

- The exact database column types for fields without explicit `@Column` definitions are determined by the configured JPA provider and MySQL dialect. The table above documents entity fields rather than claiming a manually fixed SQL type for every column.
- Product fields include validation for a nonblank name, nonnegative price and nonnegative quantity.
- User email is unique and validated as an email address. Password handling in this academic project is simplified and is not production-safe.
- Order quantity must be at least one. Order status defaults to `PLACED`.
- Payment records represent the project's simulated payment flow; no external payment provider is integrated.
- Order placement currently checks product quantity but does not reserve or decrement stock.

## Related files

- `database/all-databases.sql` — creates the four databases.
- `database/productdb.sql` — creates the Product Service table.
- `docs/setup.md` — setup and run instructions.
- `docs/testing-report.md` — automated test coverage and verification limits.
