package com.ATM.AtmSimulator.Model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "Benificiary")
public class Benificiary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private Long accountnumber;

    @Column(name = "AccountHolderName")
    private String name;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "beneficiary_id")
    private List<Address> address;


    public Benificiary() {
    }

    // Optional constructor
    public Benificiary(Long accountnumber, String name) {
        this.accountnumber = accountnumber;
        this.name = name;
    }

    // Getters & Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Long getAccountnumber() {
        return accountnumber;
    }

    public void setAccountnumber(Long accountnumber) {
        this.accountnumber = accountnumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }
}
