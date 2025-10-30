package com.tnsif.OnlineShopping.entities;


import java.util.ArrayList;
import java.util.List;

public class Customer extends User {
    private String address;
    private final ShoppingCart shoppingCart;
    private final List<Order> orders;

    public Customer(int userId, String username, String email, String address) {
        super(userId, username, email);
        this.address = address;
        this.shoppingCart = new ShoppingCart(this);
        this.orders = new ArrayList<>();
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public ShoppingCart getShoppingCart() { return shoppingCart; }
    public List<Order> getOrders() { return orders; }

    public void addOrder(Order o) { orders.add(o); }

    @Override
    public String toString() {
        return String.format("User ID: %d, Username: %s, Email: %s, Address: %s",
                userId, username, email, address);
    }
}