package com.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.app.dto.CustomerDto;
import com.app.entity.Customer;
import com.app.service.CustomerService;
import java.security.Principal;
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    

    @PostMapping
    public CustomerDto saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @GetMapping
    public List<CustomerDto> getAllCustomers() {
        return customerService.getAllCustomer();
    }
    @GetMapping("/me")
    public CustomerDto getMyProfile(Principal principal) {

        return customerService.getMyProfile(principal.getName());

    }
    @PutMapping("/me")
    public CustomerDto updateMyProfile(
            Principal principal,
            @RequestBody Customer customer) {

        return customerService.updateMyProfile(
                principal.getName(),
                customer);

    }

    @GetMapping("/{id}")
    public CustomerDto getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

   /*@PutMapping("/{id}")
    public CustomerDto updateCustomer(@PathVariable Long id,
                                   @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }*/

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Customer Deleted Successfully";
    }
}