package com.example.banking.controllers;

import com.example.banking.entities.LoanDemand;

import com.example.banking.service.LoanDemandService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan-demands")
public class LoanDemandController {

    private final LoanDemandService loanDemandService;

    public LoanDemandController(LoanDemandService loanDemandService) {
        this.loanDemandService = loanDemandService;
    }

    @PostMapping("/{clientId}")
    public ResponseEntity<LoanDemand> createLoanDemand(@PathVariable Long clientId, @RequestBody LoanDemand loanDemand) {
        return ResponseEntity.ok(loanDemandService.createLoanDemand(clientId, loanDemand));
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<LoanDemand>> getDemandsByClientId(@PathVariable Long clientId) {
        return ResponseEntity.ok(loanDemandService.getDemandsByClientId(clientId));
    }

    @GetMapping
    public ResponseEntity<List<LoanDemand>> getAllDemands() {
        return ResponseEntity.ok(loanDemandService.getAllDemands());
    }

    @PutMapping("/{demandId}/status")
    public ResponseEntity<LoanDemand> updateDemandStatus(
            @PathVariable Long demandId,
            @RequestParam String status,
            @RequestParam(required = false) Double approvedAmount
    ) {
        return ResponseEntity.ok(loanDemandService.updateDemandStatus(demandId, status, approvedAmount));
    }
}
