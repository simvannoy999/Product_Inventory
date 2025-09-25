package com.Inventory.Controller;

import com.Inventory.Demo.StockIn;
import com.Inventory.Response.InventoryResponse;
import com.Inventory.Service.StockInService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stockIn")
public class StockInController {
    public StockInController(StockInService stockInService) {
        this.stockInService = stockInService;
    }
    StockInService stockInService;

    @GetMapping("/{stockInId}")
    public ResponseEntity<Object>findByStockIn(@PathVariable ("stockInId") Long stockInId)
    {
        return InventoryResponse.responseEntity("Response StockIn detail are give here",
                HttpStatus.OK,stockInService.findByStockIn(stockInId));
    }
    @GetMapping
    public List<StockIn>findAllStockIn()
    {
        return stockInService.findAllStockIn();
    }

    @PostMapping
    public StockIn addStockIn(@RequestBody StockIn addStockIn)
    {
        return stockInService.addStock(addStockIn);
    }
    @PutMapping
    public StockIn updateStockIn(@RequestBody StockIn updateStock)
    {
        return stockInService.updateStock(updateStock);
    }
    @DeleteMapping("/{stockInId}")
    public String deleteStockId(@PathVariable ("stockInId") Long stockId)
    {
        stockInService.deleteStock(stockId);
        return "success";
    }
}
