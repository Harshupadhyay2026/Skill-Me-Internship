package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();
        OrderService orderService = new OrderService(inventory);
        FileStorage fileStorage = new FileStorage();

        inventory.loadProducts(fileStorage.loadProducts());
        orderService.setOrders(fileStorage.loadOrders());

        while(true){
            System.out.println("\n=====INVENTORY MANAGEMENT======");
            System.out.println(("1.Add Product"));
            System.out.println(("2.List Product"));
            System.out.println(("3.Increase Stock"));
            System.out.println(("4.Decrease Stock"));
            System.out.println(("5.Place Order"));
            System.out.println(("6.View Order History"));
            System.out.println(("7.Exit"));

            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("Enter Product Id ");
                    int id = sc.nextInt();
                    System.out.println("Enter Product Name ");
                    String name = sc.next();
                    System.out.println("Enter Price ");
                    double price = sc.nextDouble();
                    System.out.println("Enter Stock Quantity 1");
                    int quantity = sc.nextInt();
                    Product product = new Product(id,name,price,quantity);
                    inventory.addProduct(product);
                    break;
                case 2:
                    System.out.println("All product Lists are ");
                    inventory.listProducts();
                    break;

                case 3:
                    System.out.println("Enter your existing Id ");
                    int increseid = sc.nextInt();
                    Product p1 =  inventory.findById(increseid);
                    if(p1!=null){
                        System.out.println("Enter amount");
                        int amount = sc.nextInt();
                        p1.increaseStock(amount);
                    }
                    else{
                        System.out.println("Product not found");
                    }
                    break;

                case 4:
                    System.out.println("Enter your existing Id ");
                    int decreseid = sc.nextInt();
                    Product p2 =  inventory.findById(decreseid);
                    if(p2!=null){
                        System.out.println("Enter amount");
                        int amount = sc.nextInt();
                        p2.decreaseStock(amount);
                    }
                    else{
                        System.out.println("Product not found");
                    }
                    break;
                case 5:
                    List<OrderItem> items = new ArrayList<>();
                    System.out.print("How many items in the order? ");
                    int itemCount = sc.nextInt();
                    for (int i = 1; i <= itemCount; i++) {
                        System.out.println("Enter product ID for item " + i + ":");
                        int productId = sc.nextInt();
                        Product selectedProduct = inventory.findById(productId);
                        if (selectedProduct == null) {
                            System.out.println("Order rejected: product ID " + productId + " was not found.");
                            items.clear();
                            break;
                        }
                        System.out.println("Enter quantity:");
                        int orderQuantity = sc.nextInt();
                        items.add(new OrderItem(productId, orderQuantity, selectedProduct.getPrice()));
                    }
                    if (!items.isEmpty()) {
                        orderService.placeOrder(items);
                    }
                    break;
                case 6:
                    List<Order> orders = orderService.getOrders();
                    if (orders.isEmpty()) {
                        System.out.println("No orders found.");
                    } else {
                        for (Order order : orders) {
                            System.out.println("Order ID: " + order.getId() + " | Status: " + order.getStatus());
                            for (OrderItem item : order.getItems()) {
                                Product historyProduct = inventory.findById(item.getProductId());
                                String historyName = historyProduct == null ? "Unknown Product" : historyProduct.getName();
                                System.out.println("  " + historyName + " (ID " + item.getProductId() +
                                        ") x " + item.getQuantity() +
                                        " @ " + item.getPriceAtPurchase());
                            }
                            System.out.println("  Total: " + order.getTotal());
                            System.out.println("---------------------------------");
                        }
                    }
                    break;
                case 7:
                    System.out.println("Thanks for using Inventory System");
                    fileStorage.saveProducts(inventory.getProducts());
                    fileStorage.saveOrders(orderService.getOrders());
                    sc.close();
                    return;
                    default:
                        System.out.println("Invalid choice Try Again");

            }

        }
    }
}