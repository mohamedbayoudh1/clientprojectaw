package com.example.banking.controllers;

import com.example.banking.DTO.LoanrepayPeriodDTO;
import com.example.banking.exceptions.ResourceNotFoundException;
import com.example.banking.services.ILoanrepayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")//loan account repay tranche
public class LoanrepayController {

    private final ILoanrepayService loanrepayService;

    @Autowired
    public LoanrepayController(ILoanrepayService loanrepayService) {
        this.loanrepayService = loanrepayService;
    }

    @GetMapping("/{loanId}/periods")
    public ResponseEntity<?> getLoanPeriods(@PathVariable String loanId) {
        try {
            LoanrepayPeriodDTO loanDetails = loanrepayService.getLoanDetails(loanId);

            if (loanDetails == null || loanDetails.getRepaymentSchedule() == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No loan periods found for loan ID: " + loanId);
            }

            // Returning the periods from the repayment schedule
            return ResponseEntity.ok(loanDetails.getRepaymentSchedule().getPeriods());
        } catch (ResourceNotFoundException e) {
            // Specific resource not found
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Resource not found: " + e.getMessage());
        } catch (Exception e) {
            // General error handling
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An unexpected error occurred: " + e.getMessage());
        }
    }
}
