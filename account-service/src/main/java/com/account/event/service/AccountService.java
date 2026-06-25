package com.account.event.service;

import com.account.event.dto.TransactionRequest;
import com.account.event.entity.AccountEntity;

public interface AccountService {

    AccountEntity applyTransaction(
            String accountId,
            TransactionRequest request);

    Double getBalance(String accountId);
    
    AccountEntity getAccountDetails(String accountId);
}