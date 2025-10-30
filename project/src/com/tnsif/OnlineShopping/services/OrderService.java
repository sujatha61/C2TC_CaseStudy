package com.tnsif.OnlineShopping.services;



import com.tnsif.OnlineShopping.entities.*;

import java.util.*;

public class OrderService {
    private final Map<Integer, Order> orders = new LinkedHashMap<>();
    private final ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    // Place order using a snapshot of product quantities
    public Optional<Order> placeOrder(Customer customer, Map<Product, Integer> cartSnapshot) {
        // Validate stock
        for (Map.Entry<Product, Integer> e : cartSnapshot.entrySet()) {
            Product p = productService.getProductById(e.getKey().getProductId());
            if (p == null || e.getValue() <= 0 || e.getValue() > p.getStockQuantity()) {
                return Optional.empty(); // invalid order due to missing product or insufficient stock
            }
        }

        // Reduce stock
        for (Map.Entry<Product, Integer> e : cartSnapshot.entrySet()) {
            Product p = productService.getProductById(e.getKey().getProductId());
            p.reduceStock(e.getValue());
        }

        // Build ProductQuantityPair list
        List<ProductQuantityPair> items = new ArrayList<>();
        for (Map.Entry<Product, Integer> e : cartSnapshot.entrySet()) {
            items.add(new ProductQuantityPair(productService.getProductById(e.getKey().getProductId()), e.getValue()));
        }

        Order order = new Order(customer, items);
        orders.put(order.getOrderId(), order);
        customer.addOrder(order);
        return Optional.of(order);
    }

    public Collection<Order> listAllOrders() {
        return Collections.unmodifiableCollection(orders.values());
    }

    public Order findOrderById(int id) {
        return orders.get(id);
    }

    public boolean updateOrderStatus(int orderId, Order.Status newStatus) {
        Order o = orders.get(orderId);
        if (o == null) return false;
        o.setStatus(newStatus);
        return true;
    }
}