package com.ATM.AtmSimulator.Controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ATM.AtmSimulator.DTO.CreateAccountRequest;
import com.ATM.AtmSimulator.Model.Account;
import com.ATM.AtmSimulator.Model.User;
import com.ATM.AtmSimulator.Repository.AccountRepository;
import com.ATM.AtmSimulator.Service.UserService;

@RestController
@RequestMapping("/api/account")
public class AccountCreationController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private AccountRepository accountRepository;
    
    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@RequestBody CreateAccountRequest request) {
        try {
            // Generate a random 10-digit account number
            Long accountNumber = generateAccountNumber();
            
            // Create Account
            Account account = new Account();
            account.setAccountNumber(accountNumber);
            account.setHolderName(request.getHolderName());
            account.setBalance(request.getInitialDeposit() != null ? request.getInitialDeposit() : 0.0);
            
            Account savedAccount = accountRepository.save(account);
            
            // Create User
            User user = new User();
            user.setUsername(request.getUsername());
            user.setPassword(request.getPassword()); // Will be encoded in UserService
            user.setRole("USER");
            user.setAccount(savedAccount);
            
            User savedUser = userService.register(user);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Account created successfully");
            response.put("username", savedUser.getUsername());
            response.put("accountNumber", savedAccount.getAccountNumber());
            response.put("balance", savedAccount.getBalance());
            
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Account creation failed: " + e.getMessage());
            return ResponseEntity.status(500).body(error);
        }
    }
    
    private Long generateAccountNumber() {
        // Generate a random 10-digit number
        Random random = new Random();
        long lowerBound = 1000000000L;
        long upperBound = 9999999999L;
        return lowerBound + (long)(random.nextDouble() * (upperBound - lowerBound));
    }
}