package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();

        while(true){
            System.out.println("\n=====INVENTORY MANAGEMENT======");
            System.out.println(("1.Add Product"));
            System.out.println(("2.List Product"));
            System.out.println(("3.Increse Stock"));
            System.out.println(("4.Decrese Stock"));
            System.out.println(("5.Exist"));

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
                    System.out.println("Thanks for using Inventory System");
                    sc.close();
                    return;
                    default:
                        System.out.println("Invalid choice Try Again");

            }

        }
    }
}