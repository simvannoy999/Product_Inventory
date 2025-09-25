package com.Inventory.Service;

import com.Inventory.Demo.Customer;

import java.util.List;

public interface CustomerService {
    public Customer findByCustomer(Long customerId);
    public List<Customer>findAllCustomer();
    public Customer addCustomer(Customer customer);
    public Customer updateCustomer(Customer customer);
    public String deleteCustomer(Long customerId);
}
