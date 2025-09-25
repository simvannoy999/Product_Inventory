package com.Inventory.Service.Implement;
import com.Inventory.Demo.Customer;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.CustomerRepository;
import com.Inventory.Service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerImplement implements CustomerService {

    public CustomerImplement(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    CustomerRepository customerRepository;
    @Override
    public Customer findByCustomer(Long customerId) {
        if (customerRepository.findById(customerId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No Customer is Id : " + customerId);
        }
        return customerRepository.findById(customerId).get();
    }

    @Override
    public List<Customer> findAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public String deleteCustomer(Long customerId) {
        customerRepository.deleteById(customerId);
        return "success";
    }
}
