package com.pluralsight;

public class LineItem {
    private Product product;
    private int quantity;

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return product.getPrice() * quantity; }

    @Override
    public String toString() {
        return String.format("%-8s %-25s x%-2d $%-8.2f",
                product.getSku(), product.getName(), quantity, getTotal());
    }
}
