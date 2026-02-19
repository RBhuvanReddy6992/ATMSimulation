package com.ATM.AtmSimulator.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ATM.AtmSimulator.Repository.AccountRepository;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accr;

    public Double getBalance(Long accountNumber) {
        return accr.findBalanceByAccountNumber(accountNumber)
                .orElseThrow(() ->new RuntimeException("Account not found"));
    }
}
