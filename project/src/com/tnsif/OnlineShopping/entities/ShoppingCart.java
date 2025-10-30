package com.tnsif.OnlineShopping.entities;



import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class ShoppingCart {
    private final Customer owner;
    // product -> quantity
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    public ShoppingCart(Customer owner) {
        this.owner = owner;
    }

    public Customer getOwner() { return owner; }

    public Map<Product, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public void addProduct(Product product, int qty) {
        if (qty <= 0) return;
        items.merge(product, qty, Integer::sum);
    }

    public void removeProduct(Product product) {
        items.remove(product);
    }

    public void clear() { items.clear(); }

    public boolean isEmpty() { return items.isEmpty(); }

    public void printCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.println("Cart contents:");
        for (Entry<Product, Integer> e : items.entrySet()) {
            Product p = e.getKey();
            int q = e.getValue();
            System.out.printf("  %s (ID:%d) - Qty: %d - Price each: %.2f%n",
                    p.getName(), p.getProductId(), q, p.getPrice());
        }
    }
}