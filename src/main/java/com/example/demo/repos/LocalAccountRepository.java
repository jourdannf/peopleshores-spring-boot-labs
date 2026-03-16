package com.example.demo.repos;

import com.example.demo.entities.Account;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LocalAccountRepository implements AccountRepository{

    private List<Account> accounts = new ArrayList<>();

    LocalAccountRepository(){
        Account a1 = new Account(1, "Jourdann", 20.00);
        Account a2 = new Account(2, "Karen");
        Account a3 = new Account(3, "Lisa", 1000.00);

        accounts.add(a1);
        accounts.add(a2);
        accounts.add(a3);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accounts;
    }

    @Override
    public Account findAccountById(int id) {
        for (Account account : getAllAccounts()) {
            if (account.getId() == id) {
                return account;
            }
        }

        return null;
    }

    @Override
    public void saveAccount(Account account) {
        if (findAccountById(account.getId()) != null) {
            accounts.add(account);
        }
    }

    @Override
    public void batchInsert(List<Account> accounts) {
        for (Account account : accounts) {
            if (findAccountById(account.getId()) != null){
                accounts.add(account);
            }
        }
    }
}
