package com.ecommerce;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test void storesExactPrice() {
        Product product = new Product(101, "Mouse", new BigDecimal("19.99"));
        assertEquals(new BigDecimal("19.99"), product.getPrice());
    }
    @Test void rejectsInvalidData() {
        assertThrows(IllegalArgumentException.class, () -> new Product(0, "Mouse", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Product(1, " ", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Product(1, "Mouse", new BigDecimal("-1")));
        assertThrows(IllegalArgumentException.class, () -> new Product(1, "Mouse", new BigDecimal("0.001")));
    }
}
