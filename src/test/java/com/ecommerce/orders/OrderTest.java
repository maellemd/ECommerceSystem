package com.ecommerce.orders;

import com.ecommerce.Customer;
import com.ecommerce.Product;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private final Customer customer = new Customer(1, "Alice");
    private final Product mouse = new Product(101, "Mouse", new BigDecimal("19.99"));

    @Test void preservesOrderAfterOriginalListChanges() {
        List<Product> products = new ArrayList<>(List.of(mouse));
        Order order = new Order(5001, customer, products);
        products.clear();
        assertEquals(1, order.getProducts().size());
        assertEquals(new BigDecimal("19.99"), order.getOrderTotal());
        assertThrows(UnsupportedOperationException.class, () -> order.getProducts().clear());
    }
    @Test void rejectsEmptyOrder() {
        assertThrows(IllegalArgumentException.class, () -> new Order(5001, customer, List.of()));
    }
    @Test void enforcesStatusTransitions() {
        Order order = new Order(5001, customer, List.of(mouse));
        assertFalse(order.updateStatus(OrderStatus.DELIVERED));
        assertTrue(order.updateStatus(OrderStatus.SHIPPED));
        assertFalse(order.updateStatus(OrderStatus.CANCELLED));
        assertTrue(order.updateStatus(OrderStatus.DELIVERED));
        assertFalse(order.updateStatus(OrderStatus.PLACED));
    }
}
