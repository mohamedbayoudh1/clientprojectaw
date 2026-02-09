package com.example.banking.services;

import com.example.banking.DTO.LoanrepayPeriodDTO;

public interface ILoanrepayService {

    LoanrepayPeriodDTO getLoanDetails(String loanId) throws Exception;

}
