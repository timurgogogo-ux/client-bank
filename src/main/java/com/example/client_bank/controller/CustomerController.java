package com.example.client_bank.controller;

import com.example.client_bank.model.Account;
import com.example.client_bank.model.Customer;
import com.example.client_bank.service.AccountService;
import com.example.client_bank.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final AccountService accountService;

    public CustomerController(CustomerService customerService,
                              AccountService accountService) {
        this.customerService = customerService;
        this.accountService = accountService;
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable long id) {
        return customerService.getCustomerById(id);
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable long id,
                                   @RequestBody Customer customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/{id}")
    public boolean deleteCustomer(@PathVariable long id) {
        return customerService.deleteCustomerById(id);
    }

    @PostMapping("/{id}/accounts")
    public Account createAccount(@PathVariable long id,
                                 @RequestBody Account account) {
        return accountService.createAccountForCustomer(id, account);
    }
}