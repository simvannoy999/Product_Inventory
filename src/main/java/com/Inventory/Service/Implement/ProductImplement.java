package com.Inventory.Service.Implement;

import com.Inventory.Demo.Product;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.ProductRepository;
import com.Inventory.Service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductImplement implements ProductService {
    public ProductImplement(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    ProductRepository productRepository;

    @Override
    public Product findByProduct(Long productId) {
        if (productRepository.findById(productId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No Product is Id :" + productId);
        }
        return productRepository.findById(productId).get();
    }

    @Override
    public List<Product> findAllProduct() {
        return productRepository.findAll();
    }

    @Override
    public Product addProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public String deleteProduct(Long productId) {
        productRepository.deleteById(productId);
        return "success";
    }
}
