package org.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class OrderService {
    private final Inventory inventory;
    private final List<Order> orders;

    public OrderService(Inventory inventory) {
        this.inventory = inventory;
        this.orders = new ArrayList<>();
    }

    public void setOrders(List<Order> savedOrders) {
        orders.clear();
        orders.addAll(savedOrders);
    }

    public Order placeOrder(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            System.out.println("Order rejected: no items.");
            return null;
        }

        Map<Integer, Integer> totalQuantityByProduct = new LinkedHashMap<>();
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                System.out.println("Order rejected: quantity must be positive for product ID " + item.getProductId());
                return null;
            }

            Product product = inventory.findById(item.getProductId());
            if (product == null) {
                System.out.println("Order rejected: product ID " + item.getProductId() + " was not found.");
                return null;
            }
            totalQuantityByProduct.merge(item.getProductId(), item.getQuantity(), Integer::sum);
        }

        for (Map.Entry<Integer, Integer> entry : totalQuantityByProduct.entrySet()) {
            Product product = inventory.findById(entry.getKey());
            if (product.getStockQuantity() < entry.getValue()) {
                System.out.println("Order rejected: insufficient stock for product ID " + entry.getKey());
                return null;
            }
        }

        for (Map.Entry<Integer, Integer> entry : totalQuantityByProduct.entrySet()) {
            Product product = inventory.findById(entry.getKey());
            product.decreaseStock(entry.getValue());
        }

        int nextId = 1;
        for (Order order : orders) {
            nextId = Math.max(nextId, order.getId() + 1);
        }
        Order order = new Order(nextId, items);
        order.setStatus(Order.Status.COMPLETED);
        orders.add(order);
        System.out.println("Order placed successfully. Order ID: " + order.getId());
        return order;
    }

    public List<Order> getOrders() {
        return new ArrayList<>(orders);
    }
}
