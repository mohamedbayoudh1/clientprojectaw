package com.example.banking.controllers;

import com.example.banking.DTO.*;
import com.example.banking.entities.ApproveLoan;
import com.example.banking.entities.LoanData;
import com.example.banking.entities.LoanDisburse;
import com.example.banking.entities.LoanProcessData;
import com.example.banking.services.ILoanService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RequestMapping("loan")
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class LoanRestController {

    private final ILoanService loanService;

    @Operation(summary = "Get all loans or loans by client ID", description = "Retrieve loans, either all loans or loans filtered by clientId.")
    @GetMapping("/loans")
    public ResponseEntity<String> getLoans(@RequestParam(required = false) Long clientId) {
        if (clientId != null) {
            return loanService.getLoansByClientId(clientId);
        }
        return loanService.getLoans();
    }

    @Operation(summary = "Get loans by client ID", description = "Fetch all loans by a specific client ID.")
    @GetMapping("/loans/client/{clientId}")
    public ResponseEntity<String> getLoansByClientId(@PathVariable Long clientId) {
        return loanService.getLoansByClientId(clientId);
    }

    @Operation(summary = "Add a new loan", description = "Add a new loan by providing loan data.")
    @PostMapping("/affectLoan")
    public ResponseEntity<String> addLoan(@RequestBody LoanData loanData) {
        return loanService.addLoan(loanData);
    }

    @Operation(summary = "Approve a loan", description = "Approve a loan using its ID and provided loan data.")
    @PostMapping("/loan/approve/{id}")
    public ResponseEntity<String> approveLoan(@RequestBody ApproveLoan loanData, @PathVariable("id") String id) {
        return loanService.approveLoan(loanData, id);
    }

    @Operation(summary = "Disburse a loan", description = "Disburse a loan by its ID with provided loan data.")
    @PostMapping("/loan/disburse/{id}")
    public ResponseEntity<String> disburseLoan(@RequestBody LoanDisburse loanData, @PathVariable("id") String id) {
        return loanService.disburseLoan(loanData, id);
    }

    @Operation(summary = "Process a loan", description = "Process a loan with multiple actions.")
    @PostMapping("/loan/process")
    public ResponseEntity<String> processLoan(@RequestBody LoanProcessData loanData) {
        return loanService.processLoan(loanData);
    }

    @Operation(summary = "Calculate loan repayment", description = "Calculate loan repayment details based on provided request data.")
    @PostMapping("/calculate-loan-repayment")
    public ResponseEntity<Map<String, Object>> calculateLoanRepayment(
            @RequestBody LoanRepaymentRequestDto requestDto) {
        System.out.println("Received Loan ID: " + requestDto.getLoanId());
        System.out.println("Received Client ID: " + requestDto.getClientId());
        System.out.println("Processing repayment request...");

        // Call the service
        Map<String, Object> response = (Map<String, Object>) loanService.calculateLoanRepayment(
                requestDto.getLoanId(),
                requestDto.getClientId(),
                requestDto.getLoanRepaymentRequest()
        );

        if (response != null && !response.isEmpty()) {
            return ResponseEntity.ok(response);
        }

        // Log if response is null or empty
        System.out.println("No data to return, responding with 204.");
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Operation(summary = "Reject a loan", description = "Reject a loan using its ID and provided rejection details.")
    @PostMapping("/loan/reject/{id}")
    public ResponseEntity<String> rejectLoan(@RequestBody LoanRejectRequest loanRejectRequest, @PathVariable("id") String id) {
        return loanService.rejectLoan(loanRejectRequest, id);
    }

    @Operation(summary = "Undo loan approval", description = "Undo the loan approval using its ID and provided request data.")
    @PostMapping("/loan/undoApproval/{id}")
    public ResponseEntity<String> undoApproval(@RequestBody LoanUndoApprovalRequest loanUndoApprovalRequest, @PathVariable("id") String id) {
        return loanService.undoApproval(loanUndoApprovalRequest, id);
    }

    @Operation(summary = "Repay a loan", description = "Repay a loan by its ID using the repayment transaction request.")
    @PostMapping("/loan/repay/{loanId}")
    public ResponseEntity<String> repayLoan(@PathVariable("loanId") String loanId, @RequestBody LoanRepaymentTransactionRequest repaymentRequest) {
        return loanService.repayLoan(loanId, repaymentRequest);
    }
}
