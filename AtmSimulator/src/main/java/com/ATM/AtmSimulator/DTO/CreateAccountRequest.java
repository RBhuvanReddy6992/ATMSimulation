package com.ATM.AtmSimulator.DTO;

public class CreateAccountRequest {
    private String username;
    private String password;
    private String holderName;
    private Double initialDeposit;
    
    // Getters and Setters
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getHolderName() {
        return holderName;
    }
    
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }
    
    public Double getInitialDeposit() {
        return initialDeposit;
    }
    
    public void setInitialDeposit(Double initialDeposit) {
        this.initialDeposit = initialDeposit;
    }
}