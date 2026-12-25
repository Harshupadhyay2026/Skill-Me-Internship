package org.example;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

   private  List<Product> products;

    public Inventory() {
      products = new ArrayList<>();
    }

    public void addProduct (Product product) {
        if(findById(product.getId())!=null) {
            System.out.println("Product Id already exist");
            return;
        }

        products.add(product);
        System.out.println("product items added successfully");

    }

    public Product findById(int id) {

        for(Product p:products) {

            if(p.getId()==id){
                return p;
            }
        }
        return null;
    }

    public void listProducts(){
        if(products.isEmpty()){
            System.out.println("Inventory is empty");
            return;
        }
        for(Product p:products){
            System.out.println("ID " + p.getId());
            System.out.println("Name " + p.getName());
            System.out.println("Price " + p.getPrice());
            System.out.println("Stock " + p.getStockQuantity());

            System.out.println("---------------------------------");
        }
    }

    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void loadProducts(List<Product> savedProducts) {
        products.clear();
        for (Product product : savedProducts) {
            if (findById(product.getId()) == null) {
                products.add(product);
            }
        }
    }
}
