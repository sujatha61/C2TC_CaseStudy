package com.tnsif.OnlineShopping.services;




import com.tnsif.OnlineShopping.entities.Product;

import java.util.*;

public class ProductService {
    private final Map<Integer, Product> products = new LinkedHashMap<>();

    public boolean addProduct(Product p) {
        if (products.containsKey(p.getProductId())) return false;
        products.put(p.getProductId(), p);
        return true;
    }

    public boolean removeProduct(int productId) {
        return products.remove(productId) != null;
    }

    public Product getProductById(int id) {
        return products.get(id);
    }

    public Collection<Product> listAllProducts() {
        return Collections.unmodifiableCollection(products.values());
    }

    public boolean updateStock(int productId, int newStock) {
        Product p = products.get(productId);
        if (p == null) return false;
        p.setStockQuantity(newStock);
        return true;
    }
}