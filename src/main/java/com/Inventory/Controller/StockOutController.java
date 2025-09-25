package com.Inventory.Controller;


import com.Inventory.Demo.StockOut;
import com.Inventory.Response.InventoryResponse;
import com.Inventory.Service.StockOutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stockOut")
public class StockOutController {
    public StockOutController(StockOutService stockOutService) {
        this.stockOutService = stockOutService;
    }
    StockOutService stockOutService;

    @GetMapping("/{StockOutId}")
    public ResponseEntity<Object>findByStockOut(@PathVariable("stockOutId") Long stockOutId)
    {
        return InventoryResponse.responseEntity("Response StockOut daital are give here" ,
                HttpStatus.OK,stockOutService.findByStockOut(stockOutId));
    }
    @GetMapping
    public List<StockOut> findAllStockOut()
    {
        return stockOutService.findAllStockOut();
    }
    @PostMapping
    public StockOut addStockOut(@RequestBody StockOut addStockout)
    {
        return stockOutService.addStockOut(addStockout);
    }
    @PutMapping
    public StockOut updateStockOut(@RequestBody StockOut updateStockout)
    {
        return stockOutService.updateOut(updateStockout);
    }
    @DeleteMapping("/{stockOutId}")
    public String deleteStockOut(@PathVariable ("stockOutId") Long stockOutId)
    {
        stockOutService.deleteStockOut(stockOutId);
        return "success";
    }
}
