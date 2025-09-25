package com.Inventory.Service.Implement;

import com.Inventory.Demo.Product;
import com.Inventory.Demo.StockIn;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.ProductRepository;
import com.Inventory.Repository.StockInRepository;
import com.Inventory.Service.StockInService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockInImplement implements StockInService {

    public StockInImplement(StockInRepository stockInRepository, ProductRepository productRepository) {
        this.stockInRepository = stockInRepository;
        this.productRepository = productRepository;
    }
    StockInRepository stockInRepository;
    ProductRepository productRepository;

    @Override
    public StockIn findByStockIn(Long stockInId) {
        if (stockInRepository.findById(stockInId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No Stock is Id :" + stockInId);
        }
        return stockInRepository.findById(stockInId).get();
    }

    @Override
    public List<StockIn>findAllStockIn() {
        return stockInRepository.findAll();
    }

    @Override
    public StockIn addStock(StockIn stockIn)
    {
        stockIn.setDateIn(LocalDateTime.now());
        Product product = stockIn.getProductId();
        product.setQuantity(product.getQuantity() + stockIn.getQuantity());
        productRepository.save(product);
        return stockInRepository.save(stockIn);
    }
    @Override
    public StockIn updateStock(StockIn stockIn) {
        return stockInRepository.save(stockIn);
    }

    @Override
    public String deleteStock(Long stockInId) {
        stockInRepository.deleteById(stockInId);
        return "success";
    }
}
