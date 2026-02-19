package com.ATM.AtmSimulator.Model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class TranscationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double deposit;
    private double withdrawal;
    private double balance;

    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "account_number")
    private Account account;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getDeposit() {
		return deposit;
	}

	public void setDeposit(double deposit) {
		this.deposit = deposit;
	}

	public double getWithdrawal() {
		return withdrawal;
	}

	public void setWithdrawal(double withdrawal) {
		this.withdrawal = withdrawal;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account accountNumber) {
		this.account = accountNumber;
	}
    
    


}
