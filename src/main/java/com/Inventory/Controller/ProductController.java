package com.Inventory.Controller;

import com.Inventory.Demo.Product;
import com.Inventory.Response.InventoryResponse;
import com.Inventory.Service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/product")
public class ProductController {

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    ProductService productService;

    @GetMapping("/{productId}")
    public ResponseEntity<Object> findByProduct(@PathVariable("productId") Long productId) {
        return InventoryResponse.responseEntity("Request Product Details are give here", HttpStatus.OK, productService.findByProduct(productId));
    }
    @GetMapping
    public List<Product>findAllProduct()
    {
        return productService.findAllProduct();
    }
    @PostMapping
    public Product addProduct(@RequestBody Product addProduct)
    {
        return productService.addProduct(addProduct);
    }
    @PutMapping
    public Product updateProduct(@RequestBody Product updateProduct)
    {
        return productService.updateProduct(updateProduct);
    }
    @DeleteMapping("/{productId}")
    public String deleteProduct(@PathVariable ("productId") Long productId)
    {
        productService.deleteProduct(productId);
        return "success";
    }
}