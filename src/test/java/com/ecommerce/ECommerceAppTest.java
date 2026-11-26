package com.ecommerce;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class ECommerceAppTest {
    private String run(String input) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(input); PrintStream out = new PrintStream(bytes)) {
            ECommerceApp.run(scanner, out);
        }
        return bytes.toString(java.nio.charset.StandardCharsets.UTF_8);
    }
    @Test void handlesEndOfInput() {
        assertTrue(run("Alice\n2\n").contains("Input ended"));
    }
    @Test void completesCheckout() {
        String output = run("Alice\n2\n101\n5\ny\n0\n");
        assertTrue(output.contains("Order total: $19.99"));
        assertTrue(output.contains("Status: PLACED"));
        assertTrue(output.contains("Goodbye!"));
    }
}
