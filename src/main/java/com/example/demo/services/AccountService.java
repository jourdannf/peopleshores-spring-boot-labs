package com.example.demo.services;

import com.example.demo.entities.Account;
import org.apache.commons.lang3.exception.UncheckedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService {
    List<Account> retrieveAllAccounts();

    Account addAccount(Account newAccount);

    Account getAccountById(int id) throws UncheckedException;

    List<Account> addMultipleAccounts(List<Account> newAccounts);
}
