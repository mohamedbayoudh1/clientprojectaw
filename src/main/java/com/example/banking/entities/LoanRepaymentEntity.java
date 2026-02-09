package com.example.banking.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class LoanRepaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int loanId;
    private int clientId;
    private double totalPrincipalDisbursed;
    private double totalRepaymentExpected;
    private double totalOutstanding;

    // Add fields for any other details you need to save

    // Getters and Setters
}

