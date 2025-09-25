package com.Inventory.Controller;


import com.Inventory.Demo.Supplier;
import com.Inventory.Response.InventoryResponse;
import com.Inventory.Service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier")
public class SupplierController {
    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }
    SupplierService supplierService;

    @GetMapping("/{supplierId}")
    public ResponseEntity<Object> findBySupplier(@PathVariable ("supplierId") Long supplierId)
    {
        return InventoryResponse.responseEntity("Request Supplier Detail are give here", HttpStatus.OK,
                supplierService.findBySupplier(supplierId));
    }
    @GetMapping
    public List<Supplier>findAllSupplier()
    {
        return supplierService.findAllSupplier();
    }

    @PostMapping
    public Supplier addSupplier(@RequestBody Supplier supplier)
    {
        return supplierService.addSupplier(supplier);
    }
    @PutMapping
    public  Supplier updateSupplier(@RequestBody Supplier supplier)
    {
        return supplierService.updateSupplier(supplier);
    }
    @DeleteMapping("/{supplierId}")
    public String deleteSupplier(@PathVariable ("supplierId") Long supplierId)
    {
        supplierService.deleteSupplier(supplierId);
        return "success";
    }
}
