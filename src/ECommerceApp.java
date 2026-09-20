import com.ecommerce.Customer;
import com.ecommerce.Product;
import com.ecommerce.orders.Order;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ECommerceApp {

    public static void displayCatalog(Product[] catalog) {
        System.out.println("\nAvailable products:");
        for (int i = 0; i < catalog.length; i++) {
            System.out.println("  " + catalog[i]);
        }
    }

    public static Product findProductByName(Product[] catalog, String name) {
        for (int i = 0; i < catalog.length; i++) {
            if (catalog[i].getName().equalsIgnoreCase(name)) {
                return catalog[i];
            }
        }
        return null;
    }

    public static Product readProductName(Scanner scanner, Product[] catalog, String prompt) {
        Product match = null;

        while (match == null) {
            System.out.print(prompt);
            try {
                String input = scanner.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("Input cannot be empty. Please try again.");
                } else {
                    match = findProductByName(catalog, input);
                    if (match == null) {
                        System.out.println("No product named \"" + input + "\" was found. Please try again.");
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("No input could be read. Please try again.");
            }
        }
        return match;
    }

      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product[] catalog = {
                new Product(101, "Mouse", 19.99),
                new Product(102, "Keyboard", 49.99),
                new Product(103, "Screen", 129.99)
        };

        Customer customer = new Customer(1, "Alice");
        System.out.println("Welcome, " + customer.getName() + "!");

        displayCatalog(catalog);

        Product firstChoice = readProductName(scanner, catalog,
                "\nType the name of a product to add to your cart: ");
        customer.addToCart(firstChoice);
        System.out.println(firstChoice.getName() + " was added to the cart.");

        Product secondChoice = readProductName(scanner, catalog,
                "\nType the name of another product to add to your cart: ");
        customer.addToCart(secondChoice);
        System.out.println(secondChoice.getName() + " was added to the cart.");

        customer.displayCart();

        Product toRemove = readProductName(scanner, catalog,
                "\nType the name of a product to remove from your cart: ");
        boolean removed = customer.removeFromCart(toRemove.getProductID());
        if (removed) {
            System.out.println(toRemove.getName() + " was removed from the cart.");
        } else {
            System.out.println(toRemove.getName() + " was not in the cart.");
        }

        customer.displayCart();

        if (customer.getCartCount() == 0) {
            System.out.println("\nCart is empty, so no order can be placed.");
        } else {
            Product[] orderedProducts = customer.getCartSnapshot();
            double total = customer.calculateTotal();
            Order order = new Order(5001, customer, orderedProducts, total);
            customer.clearCart();

            System.out.println("\nOrder placed successfully!");
            System.out.println(order.generateOrderSummary());

            order.updateStatus("Shipped");
            System.out.println("\nOrder status updated.");
            System.out.println(order.generateOrderSummary());
        }

        scanner.close();
    }
}