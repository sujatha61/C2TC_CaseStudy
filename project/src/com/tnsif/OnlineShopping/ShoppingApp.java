package com.tnsif.OnlineShopping;

import com.tnsif.OnlineShopping.entities.*;
import com.tnsif.OnlineShopping.services.*;

import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

public class ShoppingApp {
    private static final Scanner sc = new Scanner(System.in);

    private final ProductService productService = new ProductService();
    private final AdminService adminService = new AdminService();
    private final CustomerService customerService = new CustomerService();
    private final OrderService orderService = new OrderService(productService);

    public static void main(String[] args) {
        new ShoppingApp().run();
    }

    private void run() {
        seedSampleData();

        while (true) {
            System.out.println("\n1. Admin Menu\n2. Customer Menu\n3. Exit\n");
            System.out.print("Choose an option: ");
            int choice = safeInt();
            if (choice == 1) adminMenu();
            else if (choice == 2) customerMenu();
            else if (choice == 3) { System.out.println("Exiting..."); break; }
            else System.out.println("Invalid option.");
        }
    }

    private void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Products");
            System.out.println("4. Create Admin");
            System.out.println("5. View Admins");
            System.out.println("6. Update Order Status");
            System.out.println("7. View Orders");
            System.out.println("8. Return");
            System.out.print("Choose an option: ");
            int c = safeInt();
            switch (c) {
                case 1 -> addProductFlow();
                case 2 -> removeProductFlow();
                case 3 -> listProducts();
                case 4 -> createAdminFlow();
                case 5 -> listAdmins();
                case 6 -> updateOrderStatusFlow();
                case 7 -> listAllOrders();
                case 8 -> { System.out.println("Exiting Admin..."); return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void customerMenu() {
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. Create Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. View Products");
            System.out.println("6. Return");
            System.out.print("Choose an option: ");
            int c = safeInt();
            switch (c) {
                case 1 -> createCustomerFlow();
                case 2 -> listCustomers();
                case 3 -> placeOrderFlow();
                case 4 -> viewCustomerOrdersFlow();
                case 5 -> listProducts();
                case 6 -> { System.out.println("Exiting Customer Menu..."); return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    // --- Admin flows ---
    private void addProductFlow() {
        System.out.print("Enter Product ID: "); int id = safeInt();
        System.out.print("Enter Product Name: "); String name = readLine();
        System.out.print("Enter Product Price: "); double price = safeDouble();
        System.out.print("Enter Stock Quantity: "); int stock = safeInt();

        Product p = new Product(id, name, price, stock);
        if (productService.addProduct(p)) System.out.println("Product added successfully!");
        else System.out.println("Product with that ID already exists.");
    }

    private void removeProductFlow() {
        System.out.print("Enter Product ID to remove: "); int id = safeInt();
        if (productService.removeProduct(id)) System.out.println("Product removed.");
        else System.out.println("Product not found.");
    }

    private void createAdminFlow() {
        System.out.print("Enter Admin ID: "); int id = safeInt();
        System.out.print("Enter Username: "); String name = readLine();
        System.out.print("Enter Email: "); String email = readLine();
        Admin a = new Admin(id, name, email);
        if (adminService.createAdmin(a)) System.out.println("Admin created successfully!");
        else System.out.println("Admin with that ID already exists.");
    }

    private void listAdmins() {
        System.out.println("Admins:");
        adminService.listAdmins().forEach(System.out::println);
    }

    private void updateOrderStatusFlow() {
        System.out.print("Enter Order ID: "); int id = safeInt();
        System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
        String s = readLine().trim().toUpperCase();
        Order.Status status;
        try {
            status = switch (s) {
                case "COMPLETED" -> Order.Status.COMPLETED;
                case "DELIVERED" -> Order.Status.DELIVERED;
                case "CANCELLED" -> Order.Status.CANCELLED;
                default -> throw new IllegalArgumentException("Bad status");
            };
        } catch (Exception ex) {
            System.out.println("Invalid status string.");
            return;
        }
        if (orderService.updateOrderStatus(id, status)) System.out.println("Order status updated.");
        else System.out.println("Order not found.");
    }

    private void listAllOrders() {
        System.out.println("Orders:");
        orderService.listAllOrders().forEach(o -> System.out.print(o.toString()));
    }

    // --- Customer flows ---
    private void createCustomerFlow() {
        System.out.print("Enter User ID: "); int id = safeInt();
        System.out.print("Enter Username: "); String name = readLine();
        System.out.print("Enter Email: "); String email = readLine();
        System.out.print("Enter Address: "); String addr = readLine();
        Customer c = new Customer(id, name, email, addr);
        if (customerService.createCustomer(c)) System.out.println("Customer created successfully!");
        else System.out.println("Customer with that ID already exists.");
    }

    private void listCustomers() {
        System.out.println("Customers:");
        customerService.listCustomers().forEach(System.out::println);
    }

    private void placeOrderFlow() {
        System.out.print("Enter Customer ID: "); int cid = safeInt();
        Customer customer = customerService.findCustomerById(cid);
        if (customer == null) { System.out.println("Customer not found."); return; }

        // Allow adding multiple products
        while (true) {
            listProducts();
            System.out.print("Enter Product ID to add to order (or -1 to complete): ");
            int pid = safeInt();
            if (pid == -1) break;
            Product p = productService.getProductById(pid);
            if (p == null) { System.out.println("Product not found."); continue; }
            System.out.print("Enter quantity: ");
            int qty = safeInt();
            if (qty <= 0) { System.out.println("Quantity must be > 0"); continue; }
            customer.getShoppingCart().addProduct(p, qty);
            System.out.println("Added to cart.");
        }

        if (customer.getShoppingCart().isEmpty()) {
            System.out.println("No items in cart; order cancelled.");
            return;
        }

        // snapshot cart
        Map<Product, Integer> snapshot = Map.copyOf(customer.getShoppingCart().getItems());
        Optional<Order> opt = orderService.placeOrder(customer, snapshot);
        if (opt.isPresent()) {
            System.out.println("Order placed successfully!");
            customer.getShoppingCart().clear();
        } else {
            System.out.println("Order failed: one or more items are unavailable in the requested quantity.");
            // optionally we can keep the cart as is
        }
    }

    private void viewCustomerOrdersFlow() {
        System.out.print("Enter Customer ID: "); int cid = safeInt();
        Customer c = customerService.findCustomerById(cid);
        if (c == null) { System.out.println("Customer not found."); return; }
        System.out.println("Orders:");
        if (c.getOrders().isEmpty()) System.out.println("No orders found.");
        else c.getOrders().forEach(o -> System.out.print(o.toString()));
    }

    // --- Helpers ---
    private void listProducts() {
        System.out.println("Products:");
        productService.listAllProducts().forEach(System.out::println);
    }

    private int safeInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Enter a valid integer: "); }
        }
    }

    private double safeDouble() {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (Exception e) { System.out.print("Enter a valid number: "); }
        }
    }

    private String readLine() {
        return sc.nextLine().trim();
    }

    private void seedSampleData() {
        productService.addProduct(new Product(101, "T-Shirt", 560.0, 100));
        productService.addProduct(new Product(102, "Trouser", 1400.0, 50));

        customerService.createCustomer(new Customer(1001, "Aniket", "aniket@gmail.com", "Nashik"));
        customerService.createCustomer(new Customer(1002, "Pooja", "pooja@gmail.com", "Pune"));

        adminService.createAdmin(new Admin(1, "Admin1", "admin1@example.com"));
    }
}