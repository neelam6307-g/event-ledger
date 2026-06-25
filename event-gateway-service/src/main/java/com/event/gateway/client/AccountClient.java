package com.event.gateway.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.event.gateway.dto.TransactionRequest;
import com.event.gateway.config.FeignConfig;

@FeignClient(
        name = "account-service",
        url = "http://localhost:8081",
        configuration = FeignConfig.class
)
public interface AccountClient {

    @PostMapping("/accounts/{accountId}/transactions")
    void applyTransaction(
            @PathVariable("accountId") String accountId,
            @RequestBody TransactionRequest request);
}
