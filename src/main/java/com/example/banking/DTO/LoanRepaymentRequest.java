package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Getter
@Setter
public class LoanRepaymentRequest {
    private String dateFormat = "dd MMMM yyyy";
    private String locale = "en";
    private String transactionProcessingStrategyCode = "mifos-standard-strategy";
    private String loanType = "individual";
    private int loanTermFrequencyType = 2;
    private int repaymentFrequencyType = 2;
    private int repaymentEvery = 1;
    private int amortizationType = 1;
    private int interestType = 0;
    private int interestCalculationPeriodType = 1;

    private String submittedOnDate; //system
    private String expectedDisbursementDate;//system

    private int loanTermFrequency=5;
    private double interestRatePerPeriod=5;


    private int productId;
    private int numberOfRepayments;
    private String principal;
    private int clientId;

    // Constructor initializes dates to today's date
    public LoanRepaymentRequest() {
        refreshDates();
    }



    // Method to refresh both dates to the current system date
    public void refreshDates() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat, Locale.ENGLISH);
        LocalDate today = LocalDate.now();

        this.submittedOnDate = today.format(formatter);
        this.expectedDisbursementDate = today.format(formatter);
    }

    public void setNumberOfRepayments(int numberOfRepayments) {
        this.numberOfRepayments = numberOfRepayments;
        this.loanTermFrequency = numberOfRepayments;
    }


}
