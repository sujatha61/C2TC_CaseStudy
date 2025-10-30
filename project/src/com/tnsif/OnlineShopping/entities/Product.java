package com.tnsif.OnlineShopping.entities;


import java.util.Objects;

public class Product {
    private final int productId;
    private String name;
    private double price;
    private int stockQuantity;

    public Product(int productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setStockQuantity(int stockQuantity) { this.stockQuantity = stockQuantity; }

    public boolean reduceStock(int qty) {
        if (qty <= 0 || qty > stockQuantity) return false;
        stockQuantity -= qty;
        return true;
    }

    public void increaseStock(int qty) {
        if (qty > 0) stockQuantity += qty;
    }

    @Override
    public String toString() {
        return String.format("Product [productId=%d, name=%s, price=%.2f, stockQuantity=%d]",
                productId, name, price, stockQuantity);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        return productId == ((Product)o).productId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(productId);
    }
}