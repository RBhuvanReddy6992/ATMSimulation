package com.ATM.AtmSimulator.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Account {

    @Id
    private Long accountNumber;

    private String holderName;
    private double balance;


    @OneToMany(mappedBy = "account")
    private List<Transaction> transactions;

    public Account() {
    }

	public Long getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(Long accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getHolderName() {
		return holderName;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public List<Transaction> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<Transaction> transactions) {
		this.transactions = transactions;
	}

	
}
