package org.example;

public class Product {
   private  int id;
   private  String name;
   private  double price;
   private  int StockQuantity;

    public Product(int id, String name, double price, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.StockQuantity = stockQuantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return StockQuantity;
    }

    public void increaseStock (int amount ) {
    if(amount>0) {
        StockQuantity = StockQuantity + amount;
        System.out.println("Stock is increased successfully to :");
    }
    else{
        System.out.println("amount should be in positive ");
        }
   }

   public void decreaseStock (int amount ) {
       if(amount<=0) {
        System.out.println("Amount must be positive ");
        return;
    }
    if(StockQuantity < amount){
        System.out.println("Insufficient Stock ! cannot decrease.");
        return ;
    }

    StockQuantity = StockQuantity - amount;

    System.out.println("Stock decreased successfully!");
    System.out.println("Remaining Stock :" + StockQuantity);

}}
