# Week 3: Product and Stock REST API

This Spring Boot REST API extends the Week 1-2 inventory and order exercises with Spring Data JPA and an in-memory H2 database.

## Run

```powershell
.\mvnw.cmd spring-boot:run
```

The database is in memory and is reset when the application stops. The H2 console is available at [http://localhost:8080/h2-console](http://localhost:8080/h2-console). Use JDBC URL `jdbc:h2:mem:inventorydb`, username `sa`, and a blank password. The `products`, `orders`, and `order_items` tables are created automatically.

## API

Create a product (IDs are supplied, as in the console project):

```powershell
curl.exe -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"id\":1,\"name\":\"Keyboard\",\"price\":49.99,\"stockQuantity\":5}"
```

List products and retrieve one product:

```powershell
curl.exe http://localhost:8080/products
curl.exe http://localhost:8080/products/1
```

Place an order using a JSON list of product IDs and quantities, then retrieve it using the returned order ID:

```powershell
curl.exe -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "[{\"productId\":1,\"quantity\":2}]"
curl.exe http://localhost:8080/orders/1
```

Try an order that exceeds the remaining stock. It returns `400 Bad Request` and does not change stock:

```powershell
curl.exe -X POST http://localhost:8080/orders -H "Content-Type: application/json" -d "[{\"productId\":1,\"quantity\":99}]"
```

Missing product/order IDs return `404 Not Found`. Invalid or unfulfillable orders return `400 Bad Request`.

## Tests

```powershell
.\mvnw.cmd test
```
