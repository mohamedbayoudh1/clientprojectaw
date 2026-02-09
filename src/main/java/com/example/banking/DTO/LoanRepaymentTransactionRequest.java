package com.example.banking.DTO;

import lombok.Data;

import java.text.SimpleDateFormat;
import java.util.Date;

@Data
public class LoanRepaymentTransactionRequest {
    private String dateFormat = "dd MMMM yyyy";
    private String locale = "en";
    private String transactionDate;
    private String transactionAmount;
    private String note;
    private String paymentTypeId;
    private String accountNumber;
    private String checkNumber;
    private String routingCode;
    private String receiptNumber;
    private String bankNumber;

    public LoanRepaymentTransactionRequest() {
        setTransactionDateToCurrentDate();
    }

    private void setTransactionDateToCurrentDate() {
        SimpleDateFormat formatter = new SimpleDateFormat(dateFormat, java.util.Locale.forLanguageTag(locale));
        this.transactionDate = formatter.format(new Date());
    }
}