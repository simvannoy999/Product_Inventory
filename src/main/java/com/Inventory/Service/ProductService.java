package com.Inventory.Service;

import com.Inventory.Demo.Product;

import java.util.List;

public interface ProductService {
    public Product findByProduct(Long productId);
    public List<Product>findAllProduct();
    public Product addProduct(Product product);
    public Product updateProduct(Product product);
    public String deleteProduct(Long productId);
}
