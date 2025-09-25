package com.Inventory.Service;

import com.Inventory.Demo.Supplier;

import java.util.List;

public interface SupplierService {

    public Supplier findBySupplier(Long supplierId);
    public List<Supplier>findAllSupplier();
    public Supplier addSupplier(Supplier supplier);
    public Supplier updateSupplier(Supplier supplier);
    public String deleteSupplier(Long supplierId);
}
