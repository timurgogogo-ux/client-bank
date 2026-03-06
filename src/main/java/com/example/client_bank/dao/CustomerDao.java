package com.example.client_bank.dao;

import com.example.client_bank.model.Customer;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CustomerDao implements Dao<Customer> {

    private final List<Customer> customers = new ArrayList<>();
    private long idCounter = 1;

    @Override
    public Customer save(Customer customer) {

        if (customer.getId() == null) {
            customer.setId(idCounter++);
            customers.add(customer);
        } else {
            deleteById(customer.getId());
            customers.add(customer);
        }

        return customer;
    }

    @Override
    public boolean delete(Customer customer) {
        return customers.remove(customer);
    }

    @Override
    public void deleteAll(List<Customer> entities) {
        customers.removeAll(entities);
    }

    @Override
    public void saveAll(List<Customer> entities) {
        for (Customer c : entities) {
            save(c);
        }
    }

    @Override
    public List<Customer> findAll() {
        return new ArrayList<>(customers);
    }

    @Override
    public boolean deleteById(long id) {
        return customers.removeIf(c -> c.getId() == id);
    }

    @Override
    public Customer getOne(long id) {
        return customers.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}