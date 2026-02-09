package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanRepaymentRequestDto {
    // Getters and setters
    private int loanId;
    private int clientId;
    private LoanRepaymentRequest loanRepaymentRequest;

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public void setLoanRepaymentRequest(LoanRepaymentRequest loanRepaymentRequest) {
        this.loanRepaymentRequest = loanRepaymentRequest;
    }
}
