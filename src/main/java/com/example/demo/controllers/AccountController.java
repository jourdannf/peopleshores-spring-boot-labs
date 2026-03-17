package com.example.demo.controllers;

import com.example.demo.entities.Account;
import com.example.demo.repos.AccountRepository;
import com.example.demo.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
@CrossOrigin
public class AccountController {
    @Autowired
    AccountService accountService;


    @GetMapping
    List<Account> getAllAccounts() {
        return accountService.retrieveAllAccounts();
    }

    @GetMapping("/{id}")
    ResponseEntity<Account> getAccountById(@PathVariable int id) {
        try {
            Account retrievedAccount = accountService.getAccountById(id);

            if (retrievedAccount == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

            return new ResponseEntity<>(retrievedAccount, HttpStatus.OK);
        }catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping
    ResponseEntity<Account> createAccount(@RequestBody Account newAccount) {
        Account response = accountService.addAccount(newAccount);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
