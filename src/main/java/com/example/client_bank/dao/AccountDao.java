package com.example.client_bank.dao;

import com.example.client_bank.model.Account;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AccountDao implements Dao<Account> {

    private final List<Account> accounts = new ArrayList<>();
    private long idCounter = 1;

    @Override
    public Account save(Account account) {

        if (account.getId() == null) {
            account.setId(idCounter++);
            accounts.add(account);
        } else {
            deleteById(account.getId());
            accounts.add(account);
        }

        return account;
    }

    @Override
    public boolean delete(Account account) {
        return accounts.remove(account);
    }

    @Override
    public void deleteAll(List<Account> entities) {
        accounts.removeAll(entities);
    }

    @Override
    public void saveAll(List<Account> entities) {
        for (Account a : entities) {
            save(a);
        }
    }

    @Override
    public List<Account> findAll() {
        return new ArrayList<>(accounts);
    }

    @Override
    public boolean deleteById(long id) {
        return accounts.removeIf(a -> a.getId() == id);
    }

    @Override
    public Account getOne(long id) {
        return accounts.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }
}