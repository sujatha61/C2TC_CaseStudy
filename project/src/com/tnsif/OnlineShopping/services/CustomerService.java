package com.tnsif.OnlineShopping.services;



import com.tnsif.OnlineShopping.entities.Customer;

import java.util.*;

public class CustomerService {
    private final Map<Integer, Customer> customers = new LinkedHashMap<>();

    public boolean createCustomer(Customer c) {
        if (customers.containsKey(c.getUserId())) return false;
        customers.put(c.getUserId(), c);
        return true;
    }

    public Customer findCustomerById(int id) {
        return customers.get(id);
    }

    public Collection<Customer> listCustomers() {
        return Collections.unmodifiableCollection(customers.values());
    }
}