# Product and Stock Console

A simple Java console application for managing a product inventory. It supports adding products, listing inventory, and increasing or decreasing stock quantities.

## Features

- Add a product with an ID, name, price, and starting stock quantity
- Prevent duplicate product IDs
- View all products and their current stock
- Increase stock for an existing product
- Decrease stock while preventing negative inventory

## Requirements

- Java 21
- Maven

## Run the Application

From the repository root:

```bash
cd Product_and_stock_console
mvn compile
java -cp target/classes org.example.Main
```

## Menu Options

1. **Add Product** - Enter the product ID, name, price, and stock quantity.
2. **List Products** - Display all products in the inventory.
3. **Increase Stock** - Add stock to a product using its ID.
4. **Decrease Stock** - Remove stock from a product using its ID.
5. **Exit** - Close the application.

## Project Structure

```text
Product_and_stock_console/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    ├── Main.java
                    ├── Inventory.java
                    └── Product.java
```
