package com.ecommerce;

public class Product {

    private int productID;

    private String name;

    private double price;

    public Product(int productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = (price < 0) ? 0 : price;
    }


    public int getProductID() {
        return productID;
    }


    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }
    public String toString() {
        return "[" + productID + "] " + name + " - $" + String.format(java.util.Locale.US, "%.2f", price);
    }
}