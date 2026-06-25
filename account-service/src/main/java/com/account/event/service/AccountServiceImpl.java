package com.account.event.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

import com.account.event.dto.TransactionRequest;
import com.account.event.entity.AccountEntity;
import com.account.event.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private static final Logger log =
            LoggerFactory.getLogger(AccountServiceImpl.class);

    private final AccountRepository repository;

    public AccountServiceImpl(AccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public AccountEntity applyTransaction(
            String accountId,
            TransactionRequest request) {

        log.info(
                "Applying transaction traceId={} accountId={} eventId={} type={} amount={}",
                MDC.get("traceId"),
                accountId,
                request.getEventId(),
                request.getType(),
                request.getAmount()
        );

        AccountEntity account = repository.findById(accountId)
                .orElseGet(() -> {
                    AccountEntity newAccount = new AccountEntity();
                    newAccount.setAccountId(accountId);
                    newAccount.setBalance(0.0);
                    return newAccount;
                });

        if ("CREDIT".equalsIgnoreCase(request.getType())) {

            account.setBalance(
                    account.getBalance() + request.getAmount());

        } else if ("DEBIT".equalsIgnoreCase(request.getType())) {

            account.setBalance(
                    account.getBalance() - request.getAmount());

        } else {

            throw new RuntimeException(
                    "Invalid transaction type: " + request.getType());
        }

        AccountEntity saved = repository.save(account);

        log.info(
                "Transaction applied successfully traceId={} accountId={} updatedBalance={}",
                MDC.get("traceId"),
                saved.getAccountId(),
                saved.getBalance()
        );

        return saved;
    }

    @Override
    public Double getBalance(String accountId) {

        log.info(
                "Fetching balance traceId={} accountId={}",
                MDC.get("traceId"),
                accountId
        );

        return repository.findById(accountId)
                .map(AccountEntity::getBalance)
                .orElse(0.0);
    }

    @Override
    public AccountEntity getAccountDetails(String accountId) {

        log.info(
                "Fetching account details traceId={} accountId={}",
                MDC.get("traceId"),
                accountId
        );

        return repository.findById(accountId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Account not found: " + accountId));
    }
}