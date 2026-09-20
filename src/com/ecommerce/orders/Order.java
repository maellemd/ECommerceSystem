package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;
public class Order {
    private int orderID;
    private Customer customer;
    private Product[] products;
    private double orderTotal;
    private String status;

    public Order(int orderID, Customer customer, Product[] products, double orderTotal) {
        this.orderID = orderID;
        this.customer = customer;
        this.products = products;
        this.orderTotal = orderTotal;
        this.status = "Placed";
    }

   
    public int getOrderID() {
        return orderID;
    }

  
    public double getOrderTotal() {
        return orderTotal;
    }

 
    public String getStatus() {
        return status;
    }

  
    public boolean updateStatus(String newStatus) {
        String[] validStatuses = { "Placed", "Shipped", "Delivered", "Cancelled" };

        for (int i = 0; i < validStatuses.length; i++) {
            if (validStatuses[i].equalsIgnoreCase(newStatus)) {
                this.status = validStatuses[i];
                return true;
            }
        }
        System.out.println("Invalid status. Status was not updated.");
        return false;
    }


    public String generateOrderSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Order #").append(orderID).append("\n");
        summary.append("Customer: ").append(customer.getName())
                .append(" (ID: ").append(customer.getCustomerID()).append(")\n");
        summary.append("Products:\n");

        for (int i = 0; i < products.length; i++) {
            summary.append("  ").append(products[i]).append("\n");
        }

        summary.append("Order total: $").append(String.format(java.util.Locale.US, "%.2f", orderTotal)).append("\n");
        summary.append("Status: ").append(status);
        return summary.toString();
    }
}