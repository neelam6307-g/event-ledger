package com.account.event.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.account.event.entity.AccountEntity;


public interface AccountRepository extends JpaRepository<AccountEntity, String> {

}