package com.ecommerce;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Product {
    private final int productId;
    private final String name;
    private final BigDecimal price;

    public Product(int productId, String name, BigDecimal price) {
        if (productId <= 0 || name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product ID and name must be valid.");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Price must be non-negative.");
        }
        this.productId = productId;
        this.name = name.trim();
        // Reject fractions of a cent rather than silently rounding a price.
        try {
            this.price = price.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Price must be a whole number of cents.", e);
        }
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }

    @Override
    public String toString() {
        return "[" + productId + "] " + name + " - $" + price.toPlainString();
    }
}
