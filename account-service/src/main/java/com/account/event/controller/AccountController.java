package com.account.event.controller;

import org.springframework.web.bind.annotation.*;

import com.account.event.dto.TransactionRequest;
import com.account.event.entity.AccountEntity;
import com.account.event.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(
            AccountService accountService) {

        this.accountService = accountService;
    }

    @PostMapping("/{accountId}/transactions")
    public AccountEntity applyTransaction(
            @PathVariable String accountId,
            @RequestBody TransactionRequest request) {
    	
    	

        return accountService
                .applyTransaction(accountId, request);
    }

    @GetMapping("/{accountId}/balance")
    public Double getBalance(
            @PathVariable String accountId) {

        return accountService
                .getBalance(accountId);
    }
    
    @GetMapping("/{accountId}")
    public AccountEntity getAccountDetails(@PathVariable String accountId) {
        return accountService.getAccountDetails(accountId);
    }

}