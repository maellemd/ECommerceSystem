package com.ecommerce;

public class Customer {
    private static final int MAX_CART_SIZE = 20;
    private int customerID;
    private String name;

    private Product[] cart;

    private int cartCount;

    
    public Customer(int customerID, String name) {
        this.customerID = customerID;
        this.name = name;
        this.cart = new Product[MAX_CART_SIZE];
        this.cartCount = 0;
    }

    public int getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public int getCartCount() {
        return cartCount;
    }

    public boolean addToCart(Product product) {
        if (cartCount >= MAX_CART_SIZE) {
            System.out.println("Cart is full. Cannot add more products.");
            return false;
        }
        cart[cartCount] = product;
        cartCount++;
        return true;
    }

    public boolean removeFromCart(int productID) {
        for (int i = 0; i < cartCount; i++) {
            if (cart[i].getProductID() == productID) {
                for (int j = i; j < cartCount - 1; j++) {
                    cart[j] = cart[j + 1];
                }
                cart[cartCount - 1] = null;
                cartCount--;
                return true;
            }
        }
        return false;
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < cartCount; i++) {
            total += cart[i].getPrice();
        }
        return total;
    }

    public Product[] getCartSnapshot() {
        Product[] snapshot = new Product[cartCount];
        for (int i = 0; i < cartCount; i++) {
            snapshot[i] = cart[i];
        }
        return snapshot;
    }

    public void clearCart() {
        for (int i = 0; i < cartCount; i++) {
            cart[i] = null;
        }
        cartCount = 0;
    }


    public void displayCart() {
        if (cartCount == 0) {
            System.out.println(name + "'s cart is empty.");
            return;
        }
        System.out.println(name + "'s cart:");
        for (int i = 0; i < cartCount; i++) {
            System.out.println("  " + cart[i]);
        }
        System.out.println("Cart total: $" + String.format(java.util.Locale.US, "%.2f", calculateTotal()));
    }
}