package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter

@Setter

public class VirtualCardResponse {

    // Getters and Setters
    private Long id;
    private String cardNumber;
    private String cardHolder;
    private double balance;
    private boolean activated;
    private Long clientId;

    // Constructors
    public VirtualCardResponse() {}

    public VirtualCardResponse(Long id, String cardNumber, String cardHolder, double balance, boolean activated, Long clientId) {
        this.id = id;
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.balance = balance;
        this.activated = activated;
        this.clientId = clientId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setCardHolder(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setActivated(boolean activated) {
        this.activated = activated;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}


