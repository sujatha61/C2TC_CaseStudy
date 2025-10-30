package com.tnsif.OnlineShopping.entities;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Order {
    public enum Status { PENDING, COMPLETED, DELIVERED, CANCELLED }

    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(1);

    private final int orderId;
    private final Customer customer;
    private final List<ProductQuantityPair> items;
    private Status status;

    public Order(Customer customer, List<ProductQuantityPair> items) {
        this.orderId = ID_GENERATOR.getAndIncrement();
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.status = Status.PENDING;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<ProductQuantityPair> getItems() { return items; }
    public Status getStatus() { return status; }

    public void setStatus(Status status) { this.status = status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Order ID: %d, Customer: %s, Status: %s%n",
                orderId, customer.getUsername(), status));
        for (ProductQuantityPair pqp : items) {
            sb.append(String.format("  Product: %s, Quantity: %d%n",
                    pqp.getProduct().getName(), pqp.getQuantity()));
        }
        return sb.toString();
    }
}