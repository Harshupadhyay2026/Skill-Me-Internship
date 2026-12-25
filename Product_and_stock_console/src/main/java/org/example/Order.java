package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public enum Status {
        PENDING,
        COMPLETED,
        CANCELLED
    }

    private final int id;
    private final List<OrderItem> items;
    private Status status;

    public Order(int id, List<OrderItem> items) {
        this.id = id;
        this.items = new ArrayList<>(items);
        this.status = Status.PENDING;
    }

    public Order(int id, List<OrderItem> items, Status status) {
        this.id = id;
        this.items = new ArrayList<>(items);
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items);
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPriceAtPurchase() * item.getQuantity();
        }
        return total;
    }
}
