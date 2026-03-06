package com.example.client_bank.service;

import com.example.client_bank.dao.AccountDao;
import com.example.client_bank.dao.CustomerDao;
import com.example.client_bank.model.Account;
import com.example.client_bank.model.Customer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountDao accountDao;
    private final CustomerDao customerDao;

    public AccountService(AccountDao accountDao, CustomerDao customerDao) {
        this.accountDao = accountDao;
        this.customerDao = customerDao;
    }

    public List<Account> getAllAccounts() {
        return accountDao.findAll();
    }

    public Account getAccountById(long id) {
        return accountDao.getOne(id);
    }

    public Account createAccount(Account account) {
        return accountDao.save(account);
    }

    public Account createAccountForCustomer(long customerId, Account account) {

        Customer customer = customerDao.getOne(customerId);

        if (customer == null) {
            throw new RuntimeException("Customer not found");
        }

        account.setCustomer(customer);
        customer.getAccounts().add(account);

        return accountDao.save(account);
    }

    public Account deposit(long id, double amount) {

        Account account = accountDao.getOne(id);

        account.setBalance(account.getBalance() + amount);

        return accountDao.save(account);
    }

    public Account withdraw(long id, double amount) {

        Account account = accountDao.getOne(id);

        if (account.getBalance() < amount) {
            throw new RuntimeException("Not enough money");
        }

        account.setBalance(account.getBalance() - amount);

        return accountDao.save(account);
    }

    public void transfer(long fromId, long toId, double amount) {

        Account from = accountDao.getOne(fromId);
        Account to = accountDao.getOne(toId);

        if (from.getBalance() < amount) {
            throw new RuntimeException("Not enough money");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        accountDao.save(from);
        accountDao.save(to);
    }
}