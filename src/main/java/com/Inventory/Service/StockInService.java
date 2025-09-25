package com.Inventory.Service;

import com.Inventory.Demo.StockIn;

import java.util.List;

public interface StockInService {
    public StockIn findByStockIn(Long stockInID);
    public List<StockIn> findAllStockIn();
    public StockIn addStock(StockIn stockIn);
    public StockIn updateStock(StockIn stockIn);
    public String deleteStock(Long stockInId);
}
