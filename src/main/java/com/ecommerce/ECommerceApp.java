package com.ecommerce;

import com.ecommerce.orders.Order;
import com.ecommerce.orders.OrderStatus;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ECommerceApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner, System.out);
        }
    }

    // Separate the console session from main so it can be tested with sample input.
    public static void run(Scanner scanner, PrintStream out) {
        Product[] catalog = {
                new Product(101, "Mouse", new BigDecimal("19.99")),
                new Product(102, "Keyboard", new BigDecimal("49.99")),
                new Product(103, "Screen", new BigDecimal("129.99"))
        };
        out.println("Welcome to ECommerceSystem!");
        String name;
        do {
            name = readLine(scanner, out, "Enter your name: ");
            if (name == null) { return; }
            if (name.isBlank()) { out.println("Name cannot be empty."); }
        } while (name.isBlank());
        Customer customer = new Customer(1, name);
        List<Order> orders = new ArrayList<>();
        int nextOrderId = 5001;
        out.println("Welcome, " + customer.getName() + "!");

        while (true) {
            out.println("\n1. View catalog\n2. Add product\n3. Remove product\n4. View cart"
                    + "\n5. Checkout\n6. View orders\n7. Simulate order status update\n0. Exit");
            String choice = readLine(scanner, out, "Choose an option: ");
            if (choice == null) { return; }
            switch (choice) {
                case "1":
                    displayCatalog(catalog, out);
                    break;
                case "2":
                case "3":
                    if (choice.equals("2")) { displayCatalog(catalog, out); }
                    else { displayCart(customer, out); }
                    String input = readLine(scanner, out, "Enter product ID: ");
                    if (input == null) { return; }
                    Integer id = parseId(input, out);
                    if (id == null) { break; }
                    if (choice.equals("2")) {
                        Product product = findProduct(catalog, id);
                        if (product == null) { out.println("Product not found."); }
                        else if (customer.addToCart(product)) { out.println("Product added."); }
                        else { out.println("Cart is full (20 items)."); }
                    } else {
                        out.println(customer.removeFromCart(id) ? "Product removed." : "Product not in cart.");
                    }
                    break;
                case "4":
                    displayCart(customer, out);
                    break;
                case "5":
                    if (customer.getCartCount() == 0) {
                        out.println("Cart is empty.");
                        break;
                    }
                    displayCart(customer, out);
                    String confirm = readLine(scanner, out, "Place order? (y/n): ");
                    if (confirm == null) { return; }
                    if (!confirm.equalsIgnoreCase("y")) {
                        out.println("Checkout cancelled; cart unchanged.");
                        break;
                    }
                    Order order = new Order(nextOrderId++, customer, customer.getCartSnapshot());
                    orders.add(order);
                    // Only empty the cart after the order has been created successfully.
                    customer.clearCart();
                    out.println("Order placed successfully!\n" + order.generateOrderSummary());
                    break;
                case "6":
                    if (orders.isEmpty()) { out.println("No orders yet."); }
                    for (Order placed : orders) {
                        out.println(placed.generateOrderSummary());
                    }
                    break;
                case "7":
                    if (!updateOrder(scanner, out, orders)) { return; }
                    break;
                case "0":
                    out.println("Goodbye!");
                    return;
                default:
                    out.println("Invalid menu option.");
            }
        }
    }

    private static String readLine(Scanner scanner, PrintStream out, String prompt) {
        out.print(prompt);
        // End of input is different from a wrong answer: stop instead of retrying forever.
        if (!scanner.hasNextLine()) {
            out.println("\nInput ended. Goodbye!");
            return null;
        }
        return scanner.nextLine().trim();
    }

    private static Integer parseId(String input, PrintStream out) {
        try {
            int id = Integer.parseInt(input);
            if (id > 0) { return id; }
        } catch (NumberFormatException e) {
            // A non-numeric or oversized ID is handled by the message below.
        }
        out.println("Enter a valid positive numeric ID.");
        return null;
    }

    private static Product findProduct(Product[] catalog, int id) {
        for (Product product : catalog) {
            if (product.getProductId() == id) { return product; }
        }
        return null;
    }

    private static void displayCatalog(Product[] catalog, PrintStream out) {
        out.println("Available products:");
        for (Product product : catalog) { out.println("  " + product); }
    }

    private static void displayCart(Customer customer, PrintStream out) {
        out.println(customer.getName() + "'s cart:");
        if (customer.getCartCount() == 0) { out.println("  Cart is empty."); }
        for (Product product : customer.getCartSnapshot()) { out.println("  " + product); }
        out.println("Cart total: $" + customer.calculateTotal().toPlainString());
    }

    private static boolean updateOrder(Scanner scanner, PrintStream out, List<Order> orders) {
        if (orders.isEmpty()) {
            out.println("No orders yet.");
            return true;
        }
        for (Order order : orders) {
            out.println("Order #" + order.getOrderId() + " - " + order.getStatus());
        }
        String input = readLine(scanner, out, "Enter order ID: ");
        if (input == null) { return false; }
        Integer id = parseId(input, out);
        if (id == null) { return true; }
        for (Order order : orders) {
            if (order.getOrderId() != id) { continue; }
            String choice = readLine(scanner, out, "1. Ship  2. Deliver  3. Cancel: ");
            if (choice == null) { return false; }
            OrderStatus requested;
            switch (choice) {
                case "1": requested = OrderStatus.SHIPPED; break;
                case "2": requested = OrderStatus.DELIVERED; break;
                case "3": requested = OrderStatus.CANCELLED; break;
                default: out.println("Invalid status option."); return true;
            }
            out.println(order.updateStatus(requested) ? "Status updated." : "Status transition not allowed.");
            out.println(order.generateOrderSummary());
            return true;
        }
        out.println("Order not found.");
        return true;
    }
}
