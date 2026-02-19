package com.ATM.AtmSimulator.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Address")
public class Address {

    @Id
    private String ifsccode;

    private String address;
    private Long pincode;

    // ✅ REQUIRED by JPA
    public Address() {
    }

    public Address(String ifsccode, String address, Long pincode) {
        this.ifsccode = ifsccode;
        this.address = address;
        this.pincode = pincode;
    }

    public String getIfsccode() {
        return ifsccode;
    }

    public void setIfsccode(String ifsccode) {
        this.ifsccode = ifsccode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getPincode() {
        return pincode;
    }

    public void setPincode(Long pincode) {
        this.pincode = pincode;
    }
}

