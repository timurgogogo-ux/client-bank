package com.example.client_bank.service;

import com.example.client_bank.dao.CustomerDao;
import com.example.client_bank.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerDao customerDao;

    public CustomerService(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    public List<Customer> getAllCustomers() {
        return customerDao.findAll();
    }

    public Customer getCustomerById(long id) {
        return customerDao.getOne(id);
    }

    public Customer createCustomer(Customer customer) {
        return customerDao.save(customer);
    }

    public Customer updateCustomer(long id, Customer updatedCustomer) {

        Customer existing = customerDao.getOne(id);

        if (existing == null) {
            throw new RuntimeException("Customer not found");
        }

        existing.setName(updatedCustomer.getName());
        existing.setEmail(updatedCustomer.getEmail());
        existing.setAge(updatedCustomer.getAge());

        return customerDao.save(existing);
    }

    public boolean deleteCustomerById(long id) {
        return customerDao.deleteById(id);
    }
}