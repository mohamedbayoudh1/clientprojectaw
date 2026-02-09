package com.example.banking.controllers;


import com.example.banking.DTO.BusinessLoanDemandRequest;
import com.example.banking.DTO.LoanDemandStatusDTO;
import com.example.banking.entities.BusinessLoanDemand;
import com.example.banking.service.BusinessLoanDemandService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/business-loan-demands")
public class BusinessLoanDemandController {

    @Autowired
    private BusinessLoanDemandService businessLoanDemandService;

    // Endpoint to create a new business loan demand
    @PostMapping
    public ResponseEntity<BusinessLoanDemand> createBusinessLoanDemand(@Valid @RequestBody BusinessLoanDemandRequest request) {
        BusinessLoanDemand createdLoanDemand = businessLoanDemandService.createBusinessLoanDemand(request);
        return new ResponseEntity<>(createdLoanDemand, HttpStatus.CREATED);
    }

    // Endpoint to get all business loan demands
    @GetMapping
    public ResponseEntity<List<BusinessLoanDemand>> getAllBusinessLoanDemands() {
        List<BusinessLoanDemand> loanDemands = businessLoanDemandService.getAllBusinessLoanDemands();
        return new ResponseEntity<>(loanDemands, HttpStatus.OK);
    }

    // Endpoint to get loan demands by client ID
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<BusinessLoanDemand>> getDemandsByClientId(@PathVariable Long clientId) {
        List<BusinessLoanDemand> loanDemands = businessLoanDemandService.getDemandsByClientId(clientId);
        if (!loanDemands.isEmpty()) {
            return new ResponseEntity<>(loanDemands, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT); // Return 204 if no demands are found
        }
    }

//for the client to get his
    @GetMapping("/client/{clientId}/status")
    public ResponseEntity<List<LoanDemandStatusDTO>> getLoanDemandStatusByClientId(@PathVariable Long clientId) {
        List<LoanDemandStatusDTO> statusDTOs = businessLoanDemandService.getLoanDemandStatusByClientId(clientId);

        if (!statusDTOs.isEmpty()) {
            return new ResponseEntity<>(statusDTOs, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }



    // Endpoint to get a business loan demand by its ID
    @GetMapping("/{id}")
    public ResponseEntity<BusinessLoanDemand> getBusinessLoanDemandById(@PathVariable Long id) {
        BusinessLoanDemand loanDemand = businessLoanDemandService.getBusinessLoanDemandById(id);
        if (loanDemand != null) {
            return new ResponseEntity<>(loanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to update an existing business loan demand
    @PutMapping("/{id}")
    public ResponseEntity<BusinessLoanDemand> updateBusinessLoanDemand(
            @PathVariable Long id,
            @Valid @RequestBody BusinessLoanDemandRequest request) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.updateBusinessLoanDemand(id, request);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to delete a business loan demand
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBusinessLoanDemand(@PathVariable Long id) {
        boolean deleted = businessLoanDemandService.deleteBusinessLoanDemand(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    // Endpoint to approve a business loan demand
    @PutMapping("/{id}/approve")
    public ResponseEntity<BusinessLoanDemand> approveBusinessLoanDemand(@PathVariable Long id) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.approveLoanDemand(id);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to disapprove a business loan demand
    @PutMapping("/{id}/disapprove")
    public ResponseEntity<BusinessLoanDemand> disapproveBusinessLoanDemand(@PathVariable Long id) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.disapproveLoanDemand(id);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to change status to PENDING
    @PutMapping("/{id}/set-pending")
    public ResponseEntity<BusinessLoanDemand> setLoanDemandToPending(@PathVariable Long id) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.changeLoanDemandStatus(id, BusinessLoanDemand.DemandStatus.PENDING);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Endpoint to change status to INACTIVE
    @PutMapping("/{id}/set-inactive")
    public ResponseEntity<BusinessLoanDemand> setLoanDemandToInactive(@PathVariable Long id) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.changeLoanDemandStatus(id, BusinessLoanDemand.DemandStatus.INACTIVE);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/{id}/update-status")
    public ResponseEntity<BusinessLoanDemand> updateLoanDemandStatus(@PathVariable Long id, @RequestParam BusinessLoanDemand.DemandStatus status) {
        BusinessLoanDemand updatedLoanDemand = businessLoanDemandService.changeLoanDemandStatus(id, status);
        if (updatedLoanDemand != null) {
            return new ResponseEntity<>(updatedLoanDemand, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
