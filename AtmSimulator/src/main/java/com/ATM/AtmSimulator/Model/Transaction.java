package com.ATM.AtmSimulator.Model;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double deposit;
    private double balance;


    @ManyToOne
    @JoinColumn(name = "account_number")
    private Account account;

    public Transaction() {
    }

    public Transaction(double deposit, double balance, Account account) {
        this.deposit = deposit;
        this.balance = balance;
        this.account = account;
    }
}
