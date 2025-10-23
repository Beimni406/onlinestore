package com.pluralsight;

import java.util.*;

public class Cart {
    private List<LineItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) {
        for (LineItem item : items) {
            if (item.getProduct().getSku().equalsIgnoreCase(product.getSku())) {
                int newQty = item.getQuantity() + quantity;
                items.set(items.indexOf(item), new LineItem(product, newQty));
                return;
            }
        }
        items.add(new LineItem(product, quantity));
    }

    public void displayCart() {
        if (items.isEmpty()) {
            System.out.println("🛒 Your cart is empty.");
            return;
        }
        System.out.println("\n===== CART ITEMS =====");
        for (LineItem item : items) System.out.println(item);
        System.out.printf("\nTotal: $%.2f\n", getTotal());
    }

    public double getTotal() {
        double total = 0;
        for (LineItem item : items) total += item.getTotal();
        return total;
    }

    public void clear() { items.clear(); }
}
