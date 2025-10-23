package com.pluralsight;

import java.util.*;

public class StoreApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> products = Utils.loadProducts("products.csv");
        Cart cart = new Cart();

        while (true) {
            System.out.println("\n=== ONLINE STORE ===");
            System.out.println("1. Display Products");
            System.out.println("2. Display Cart");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> displayProducts(sc, products, cart);
                case 2 -> displayCart(sc, cart);
                case 3 -> {
                    System.out.println("Thank you for shopping!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void displayProducts(Scanner sc, List<Product> products, Cart cart) {
        System.out.println("\n=== PRODUCTS ===");
        for (Product p : products) System.out.println(p);

        System.out.print("\nEnter SKU to add to cart or 'back': ");
        String sku = sc.nextLine();
        if (sku.equalsIgnoreCase("back")) return;

        Product product = Utils.findBySku(products, sku);
        if (product == null) {
            System.out.println("❌ Product not found.");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt(); sc.nextLine();
        cart.addItem(product, qty);
        System.out.println("✅ Added to cart!");
    }

    private static void displayCart(Scanner sc, Cart cart) {
        cart.displayCart();
        System.out.print("1. Checkout | 2. Back: ");
        int choice = sc.nextInt(); sc.nextLine();
        if (choice == 1) checkout(sc, cart);
    }

    private static void checkout(Scanner sc, Cart cart) {
        double total = cart.getTotal();
        System.out.printf("Total due: $%.2f\nEnter payment amount: ", total);
        double payment = sc.nextDouble(); sc.nextLine();

        if (payment < total) {
            System.out.println("❌ Insufficient payment!");
            return;
        }

        double change = payment - total;
        System.out.printf("✅ Payment accepted. Change: $%.2f\n", change);
        System.out.println("🧾 Receipt:");
        cart.displayCart();
        System.out.printf("Change: $%.2f\n", change);
        cart.clear();
        System.out.println("Returning to home screen...");
    }
}
