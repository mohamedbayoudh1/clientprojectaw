package com.example.banking.DTO;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BusinessLoanDemandRequest {

    @NotNull
    private String businessName;

    @NotNull
    private String registrationNumber;

    @NotNull
    private String email;

    @NotNull
    private String phone;

    @NotNull
    private String businessType;

    @NotNull
    private int yearsFounded;

    @NotNull
    private double annualRevenue;

    @NotNull
    private double loanAmount;

    @NotNull
    private String loanPurpose;

    @NotNull
    private String businessRegistration;

    @NotNull
    private String financialStatements;

    @NotNull
    private String taxReturns;

    @NotNull
    private String bankStatements;

    @NotNull
    private String businessPlan;

    private Long clientId;

    private Long fineractClientId;

    private String status;

    private boolean isDisbursed;
}

