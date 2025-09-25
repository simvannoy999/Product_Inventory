package com.Inventory.Service;

import com.Inventory.Demo.StockOut;

import java.util.List;

public interface StockOutService {
    public StockOut findByStockOut(Long stockOutId);
    public List<StockOut>findAllStockOut();
    public StockOut addStockOut(StockOut stockOut);
    public StockOut updateOut(StockOut stockOut);
    public String deleteStockOut(Long stockOutId);
}
