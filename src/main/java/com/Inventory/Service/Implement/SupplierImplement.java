package com.Inventory.Service.Implement;

import com.Inventory.Demo.Supplier;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.SupplierRepository;
import com.Inventory.Service.SupplierService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SupplierImplement implements SupplierService {

    public SupplierImplement(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }
    SupplierRepository supplierRepository;

    @Override
    public Supplier findBySupplier(Long supplierId) {

        if (supplierRepository.findById(supplierId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No Supplier is Id : " + supplierId);
        }
        return supplierRepository.findById(supplierId).get();
    }
    @Override
    public List<Supplier> findAllSupplier() {
        return supplierRepository.findAll();
    }
    @Override
    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }
    @Override
    public Supplier updateSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }
    @Override
    public String deleteSupplier(Long supplierId) {

        supplierRepository.deleteById(supplierId);
        return "success";
    }
}
