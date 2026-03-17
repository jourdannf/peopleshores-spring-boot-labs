package com.example.demo.services;

import com.example.demo.entities.Account;
import com.example.demo.repos.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LocalAccountService implements AccountService {

    private final AccountRepository accountRepository;

    public LocalAccountService(AccountRepository accRepo) {
        this.accountRepository = accRepo;
    }

    @Override
    public List<Account> retrieveAllAccounts() {
        System.out.println("Retrieving all accounts... ");

        return accountRepository.getAllAccounts();
    }

    @Override
    public Account addAccount(Account newAccount) {
        if(accountRepository.findAccountById(newAccount.getId()) != null) {
            accountRepository.saveAccount(newAccount);
        }
        return newAccount;
    }
}
