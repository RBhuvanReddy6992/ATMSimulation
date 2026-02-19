package com.ATM.AtmSimulator.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ATM.AtmSimulator.Model.Account;
import com.ATM.AtmSimulator.Model.TranscationHistory;
import com.ATM.AtmSimulator.Repository.AccountRepository;
import com.ATM.AtmSimulator.Repository.TranscationHistoryRepository;

import jakarta.transaction.Transactional;

@Service
public class TranscationService {
    
    @Autowired
    AccountRepository ar;
    
    @Autowired
    TranscationHistoryRepository tr;
    
    @Transactional
    public void withDraw(Long accountnumber, Double amount) {
        Account acc = ar.findById(accountnumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        ar.save(acc); // Don't forget to save!
        
        TranscationHistory ts = new TranscationHistory();
        ts.setAccount(acc);
        ts.setBalance(acc.getBalance());
        ts.setWithdrawal(amount);
        ts.setDeposit(0);
        ts.setDateTime(LocalDateTime.now());
        
        tr.save(ts);
    }
    
    @Transactional
    public void deposit(Long accountNumber, Double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Invalid deposit amount");
        }

        Account acc = ar.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Update balance
        acc.setBalance(acc.getBalance() + amount);
        ar.save(acc); // Save the account

        // Create transaction record
        TranscationHistory tx = new TranscationHistory();
        tx.setAccount(acc);
        tx.setDeposit(amount);
        tx.setWithdrawal(0);
        tx.setBalance(acc.getBalance());
        tx.setDateTime(LocalDateTime.now());

        tr.save(tx);
    }

    @Transactional
    public void transfer(Long fromAccountNumber,
                         Long toAccountNumber,
                         Double amount) {

        if (amount <= 0) {
            throw new RuntimeException("Invalid transfer amount");
        }

        Account sender = ar.findById(fromAccountNumber)
                .orElseThrow(() -> new RuntimeException("Sender account not found"));

        Account receiver = ar.findById(toAccountNumber)
                .orElseThrow(() -> new RuntimeException("Receiver account not found"));

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Update balances
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);
        
        ar.save(sender);
        ar.save(receiver);

        // Sender transaction 
        TranscationHistory senderTx = new TranscationHistory();
        senderTx.setAccount(sender);
        senderTx.setWithdrawal(amount);
        senderTx.setDeposit(0);
        senderTx.setBalance(sender.getBalance());
        senderTx.setDateTime(LocalDateTime.now());

        // Receiver transaction 
        TranscationHistory receiverTx = new TranscationHistory();
        receiverTx.setAccount(receiver);
        receiverTx.setDeposit(amount);
        receiverTx.setWithdrawal(0);
        receiverTx.setBalance(receiver.getBalance());
        receiverTx.setDateTime(LocalDateTime.now());

        tr.save(senderTx);
        tr.save(receiverTx);
    }
    
    public List<TranscationHistory> getHistory(Long accountNumber) {

        if (accountNumber == null) {
            throw new RuntimeException("Account number cannot be null");
        }

        List<TranscationHistory> history =
                tr.findByAccount_AccountNumber(accountNumber);

        if (history.isEmpty()) {
            throw new RuntimeException("No transactions found for this account");
        }

        return history;
    }
}