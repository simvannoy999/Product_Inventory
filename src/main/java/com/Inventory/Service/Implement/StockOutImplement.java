package com.Inventory.Service.Implement;

import com.Inventory.Demo.Product;
import com.Inventory.Demo.StockOut;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.ProductRepository;
import com.Inventory.Repository.StockOutRepository;
import com.Inventory.Service.StockOutService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockOutImplement implements StockOutService {

    public StockOutImplement(StockOutRepository stockOutRepository, ProductRepository productRepository) {
        this.stockOutRepository = stockOutRepository;
        this.productRepository = productRepository;
    }
    StockOutRepository stockOutRepository;
    ProductRepository productRepository;

    @Override
    public StockOut findByStockOut(Long stockOutId) {

        if (stockOutRepository.findById(stockOutId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No StockOut is Id :" + stockOutId);
        }
        return stockOutRepository.findById(stockOutId).get();
    }

    @Override
    public List<StockOut> findAllStockOut() {
        return stockOutRepository.findAll();
    }

    @Override
    public StockOut addStockOut(StockOut stockOut) {
        stockOut.setDateOut(LocalDateTime.now());

        Product product = stockOut.getProductId();
        product.setQuantity(product.getQuantity() + stockOut.getQuantity());
        productRepository.save(product);
        return stockOutRepository.save(stockOut);
    }

    @Override
    public StockOut updateOut(StockOut stockOut) {
        return stockOutRepository.save(stockOut);
    }

    @Override
    public String deleteStockOut(Long stockOutId) {
        stockOutRepository.deleteById(stockOutId);
        return "success";
    }
}
