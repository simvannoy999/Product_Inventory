package com.Inventory.Controller;


import com.Inventory.Demo.Customer;
import com.Inventory.Service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/customer")
public class CustomerController {

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    CustomerService customerService;

    @GetMapping("/customerId")
    public Customer findByCustomer(@PathVariable ("customerId") Long customerId)
    {
        return customerService.findByCustomer(customerId);
    }
    @GetMapping
    public List<Customer> findAllCustomer()
    {
        return customerService.findAllCustomer();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer)
    {
        return  customerService.addCustomer(customer);
    }
    @PutMapping
    public Customer updateCustomer(@RequestBody Customer customer)
    {
        return customerService.updateCustomer(customer);
    }
    @DeleteMapping("/{customerId}")
    public String deleteCustomer(@PathVariable ("customerId") Long customerId)
    {
        customerService.deleteCustomer(customerId);
        return "Success";
    }
}
