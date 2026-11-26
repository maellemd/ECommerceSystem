package com.ecommerce;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    private static final int MAX_CART_SIZE = 20;
    private final int customerId;
    private final String name;
    private final List<Product> cart = new ArrayList<>();

    public Customer(int customerId, String name) {
        if (customerId <= 0 || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer ID and name must be valid.");
        }
        this.customerId = customerId;
        this.name = name.trim();
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }
    public int getCartCount() { return cart.size(); }

    public boolean addToCart(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }
        // Keep the original limit even though ArrayList can grow automatically.
        if (cart.size() >= MAX_CART_SIZE) {
            return false;
        }
        cart.add(product);
        return true;
    }

    public boolean removeFromCart(int productId) {
        // Remove only one unit if the customer added the same product twice.
        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).getProductId() == productId) {
                cart.remove(i);
                return true;
            }
        }
        return false;
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = new BigDecimal("0.00");
        for (Product product : cart) {
            total = total.add(product.getPrice());
        }
        return total;
    }

    public List<Product> getCartSnapshot() {
        // Return a separate, read-only list so checkout cannot change the cart.
        return List.copyOf(cart);
    }

    public void clearCart() {
        cart.clear();
    }
}
