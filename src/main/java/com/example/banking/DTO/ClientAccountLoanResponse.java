package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
public class ClientAccountLoanResponse {
    private Long loanId;
    private String accountNo;
    private String productName;
    private String status;
    private String currency;
    private Double originalLoan;
    private Double loanBalance;
    private LocalDate actualMaturityDate;


}
