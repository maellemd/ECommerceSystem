import com.ecommerce.*;
import com.ecommerce.orders.*;
import java.math.BigDecimal;
import java.util.*;
import java.io.*;

public class SmokeChecks {
    private static int count;
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
        count++;
        System.out.println("PASS: " + name);
    }
    private static boolean rejects(Runnable action) {
        try { action.run(); return false; }
        catch (IllegalArgumentException e) { return true; }
    }
    private static String session(String input) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(input); PrintStream out = new PrintStream(bytes)) {
            ECommerceApp.run(scanner, out);
        }
        return bytes.toString(java.nio.charset.StandardCharsets.UTF_8);
    }
    public static void main(String[] args) {
        Product p = new Product(101, "Mouse", new BigDecimal("0.10"));
        Product q = new Product(102, "Keyboard", new BigDecimal("0.20"));
        check(rejects(() -> new Product(0,"Mouse",BigDecimal.ONE)), "invalid product ID");
        check(rejects(() -> new Product(1," ",BigDecimal.ONE)), "blank product name");
        check(rejects(() -> new Product(1,"Mouse",new BigDecimal("-1"))), "negative price");
        check(rejects(() -> new Product(1,"Mouse",new BigDecimal("1.001"))), "fractional cent");
        check(rejects(() -> new Product(1,"Mouse",null)), "null price");
        check(rejects(() -> new Customer(1," ")), "blank customer name");
        Customer c = new Customer(1,"Alice");
        check(rejects(() -> c.addToCart(null)), "null cart product");
        c.addToCart(p); c.addToCart(q);
        check(c.calculateTotal().equals(new BigDecimal("0.30")), "exact decimal sum");
        c.addToCart(p);
        check(c.removeFromCart(101) && c.getCartCount()==2 && c.getCartSnapshot().equals(List.of(q,p)), "remove one duplicate and preserve order");
        check(!c.removeFromCart(999), "missing product removal");
        List<Product> source = new ArrayList<>(c.getCartSnapshot());
        Order o = new Order(5001,c,source);
        source.clear(); c.clearCart();
        check(o.getProducts().size()==2 && o.getOrderTotal().equals(new BigDecimal("0.30")), "order snapshot and total survive cart clearing");
        boolean readonly=false; try { o.getProducts().clear(); } catch (UnsupportedOperationException e) { readonly=true; }
        check(readonly, "order list is read-only");
        check(rejects(() -> new Order(1,c,List.of())), "empty order rejected");
        check(!o.updateStatus(OrderStatus.DELIVERED) && o.getStatus()==OrderStatus.PLACED, "cannot skip shipping");
        check(o.updateStatus(OrderStatus.SHIPPED) && !o.updateStatus(OrderStatus.CANCELLED), "shipping and cancellation rule");
        check(o.updateStatus(OrderStatus.DELIVERED) && !o.updateStatus(OrderStatus.PLACED), "delivery is terminal");
        Order cancelled = new Order(2,c,List.of(p));
        check(cancelled.updateStatus(OrderStatus.CANCELLED) && !cancelled.updateStatus(OrderStatus.SHIPPED), "cancellation is terminal");
        for(int i=0;i<20;i++) c.addToCart(p);
        check(c.getCartCount()==20 && !c.addToCart(p), "cart capacity");
        check(session("").contains("Input ended"), "EOF before name");
        check(session("Alice\n2\n").contains("Input ended"), "EOF during product selection");
        check(session(" \nAlice\n9\n2\nabc\n2\n999\n5\n0\n").contains("Cart is empty."), "invalid input session completes");
        String invalid=session(" \nAlice\n9\n2\nabc\n2\n999\n0\n");
        check(invalid.contains("Name cannot be empty") && invalid.contains("Invalid menu option") && invalid.contains("valid positive numeric ID") && invalid.contains("Product not found"), "invalid input feedback");
        String shopping=session("Alice\n2\n101\n2\n102\n3\n101\n5\nn\n4\n5\ny\n2\n103\n5\ny\n7\n5001\n1\n7\n5001\n2\n6\n0\n");
        check(shopping.contains("Checkout cancelled; cart unchanged") && shopping.contains("Order total: $49.99") && shopping.contains("Order #5002") && shopping.contains("Order total: $129.99") && shopping.contains("Status: DELIVERED") && shopping.contains("Goodbye!"), "multiple orders, cancellation, checkout, delivery and exit");
        System.out.println(count + " checks passed.");
    }
}
