package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import java.math.BigDecimal;
import java.util.List;

public class Order {
    private final int orderId;
    private final int customerId;
    private final String customerName;
    private final List<Product> products;
    private final BigDecimal orderTotal;
    private OrderStatus status = OrderStatus.PLACED;

    public Order(int orderId, Customer customer, List<Product> products) {
        if (orderId <= 0 || customer == null || products == null || products.isEmpty()) {
            throw new IllegalArgumentException("An order needs an ID, customer and products.");
        }
        for (Product product : products) {
            if (product == null) {
                throw new IllegalArgumentException("Order products cannot be null.");
            }
        }
        this.orderId = orderId;
        this.customerId = customer.getCustomerId();
        this.customerName = customer.getName();
        // Products are immutable, so copying the list is enough to preserve prices.
        this.products = List.copyOf(products);
        BigDecimal total = new BigDecimal("0.00");
        for (Product product : this.products) {
            total = total.add(product.getPrice());
        }
        this.orderTotal = total;
    }

    public int getOrderId() { return orderId; }
    public BigDecimal getOrderTotal() { return orderTotal; }
    public OrderStatus getStatus() { return status; }
    public List<Product> getProducts() { return products; }

    public boolean updateStatus(OrderStatus newStatus) {
        // In this simulation, cancellation is only allowed before shipping.
        boolean allowed = (status == OrderStatus.PLACED &&
                (newStatus == OrderStatus.SHIPPED || newStatus == OrderStatus.CANCELLED))
                || (status == OrderStatus.SHIPPED && newStatus == OrderStatus.DELIVERED);
        if (allowed) {
            status = newStatus;
        }
        return allowed;
    }

    public String generateOrderSummary() {
        StringBuilder summary = new StringBuilder();
        summary.append("Order #").append(orderId).append('\n');
        summary.append("Customer: ").append(customerName)
                .append(" (ID: ").append(customerId).append(")\nProducts:\n");
        for (Product product : products) {
            summary.append("  ").append(product).append('\n');
        }
        summary.append("Order total: $").append(orderTotal.toPlainString()).append('\n');
        summary.append("Status: ").append(status);
        return summary.toString();
    }
}
