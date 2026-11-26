package com.ecommerce;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {
    private final Product mouse = new Product(101, "Mouse", new BigDecimal("0.10"));
    private final Customer customer = new Customer(1, "Alice");

    @Test void calculatesExactTotalAndRemovesOneItem() {
        customer.addToCart(mouse);
        customer.addToCart(mouse);
        assertEquals(new BigDecimal("0.20"), customer.calculateTotal());
        assertTrue(customer.removeFromCart(101));
        assertEquals(1, customer.getCartCount());
        assertFalse(customer.removeFromCart(999));
    }
    @Test void respectsCartLimit() {
        for (int i = 0; i < 20; i++) assertTrue(customer.addToCart(mouse));
        assertFalse(customer.addToCart(mouse));
        assertEquals(20, customer.getCartCount());
    }
    @Test void rejectsNullProduct() {
        assertThrows(IllegalArgumentException.class, () -> customer.addToCart(null));
    }
}
