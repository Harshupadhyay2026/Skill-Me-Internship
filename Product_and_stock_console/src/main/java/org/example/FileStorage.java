package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {
    private final Path productsFile;
    private final Path ordersFile;

    public FileStorage() {
        this("products.txt", "orders.txt");
    }

    public FileStorage(String productsFile, String ordersFile) {
        this.productsFile = Paths.get(productsFile);
        this.ordersFile = Paths.get(ordersFile);
    }

    public void saveProducts(List<Product> products) {
        try (BufferedWriter writer = Files.newBufferedWriter(productsFile)) {
            for (Product product : products) {
                writer.write(product.getId() + "," + product.getName() + "," +
                        product.getPrice() + "," + product.getStockQuantity());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save products: " + e.getMessage());
        }
    }

    public List<Product> loadProducts() {
        List<Product> products = new ArrayList<>();
        if (!Files.exists(productsFile)) {
            return products;
        }

        try (BufferedReader reader = Files.newBufferedReader(productsFile)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split(",", -1);
                if (fields.length != 4) {
                    continue;
                }
                try {
                    products.add(new Product(
                            Integer.parseInt(fields[0].trim()),
                            fields[1].trim(),
                            Double.parseDouble(fields[2].trim()),
                            Integer.parseInt(fields[3].trim())
                    ));
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load products: " + e.getMessage());
        }
        return products;
    }

    public void saveOrders(List<Order> orders) {
        try (BufferedWriter writer = Files.newBufferedWriter(ordersFile)) {
            for (Order order : orders) {
                for (OrderItem item : order.getItems()) {
                    writer.write(order.getId() + "|" + order.getStatus() + "|" +
                            item.getProductId() + "," + item.getQuantity() + "," +
                            item.getPriceAtPurchase());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Could not save orders: " + e.getMessage());
        }
    }

    public List<Order> loadOrders() {
        List<Order> orders = new ArrayList<>();
        if (!Files.exists(ordersFile)) {
            return orders;
        }

        java.util.Map<Integer, List<OrderItem>> itemsByOrder = new java.util.LinkedHashMap<>();
        java.util.Map<Integer, Order.Status> statuses = new java.util.LinkedHashMap<>();

        try (BufferedReader reader = Files.newBufferedReader(ordersFile)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split("\\|", -1);
                if (fields.length != 3) {
                    continue;
                }
                String[] itemFields = fields[2].split(",", -1);
                if (itemFields.length != 3) {
                    continue;
                }
                try {
                    int orderId = Integer.parseInt(fields[0].trim());
                    Order.Status status = Order.Status.valueOf(fields[1].trim());
                    OrderItem item = new OrderItem(
                            Integer.parseInt(itemFields[0].trim()),
                            Integer.parseInt(itemFields[1].trim()),
                            Double.parseDouble(itemFields[2].trim())
                    );
                    itemsByOrder.computeIfAbsent(orderId, key -> new ArrayList<>()).add(item);
                    statuses.put(orderId, status);
                } catch (RuntimeException ignored) {
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load orders: " + e.getMessage());
        }

        for (Integer orderId : itemsByOrder.keySet()) {
            orders.add(new Order(orderId, itemsByOrder.get(orderId), statuses.get(orderId)));
        }
        return orders;
    }
}
