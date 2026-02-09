package com.example.banking.service;

import com.example.banking.entities.LoanDemand;
import com.example.banking.entities.LocalClient;
import com.example.banking.exceptions.ResourceNotFoundException;

import com.example.banking.repository.ClientRepository;
import com.example.banking.repository.LoanDemandRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LoanDemandService {

    private final LoanDemandRepository loanDemandRepository;
    private final ClientRepository clientRepository;

    public LoanDemandService(LoanDemandRepository loanDemandRepository, ClientRepository clientRepository) {
        this.loanDemandRepository = loanDemandRepository;
        this.clientRepository = clientRepository;
    }

    public LoanDemand createLoanDemand(Long clientId, LoanDemand loanDemand) {
        LocalClient client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id: " + clientId));

        loanDemand.setClient(client);
        loanDemand.setStatus("Pending");
        loanDemand.setSubmittedOnDate(LocalDate.now().toString());

        return loanDemandRepository.save(loanDemand);
    }

    public List<LoanDemand> getDemandsByClientId(Long clientId) {
        return loanDemandRepository.findByClientId(clientId);
    }

    public List<LoanDemand> getAllDemands() {
        return loanDemandRepository.findAll();
    }

    public LoanDemand updateDemandStatus(Long demandId, String status, Double approvedAmount) {
        LoanDemand loanDemand = loanDemandRepository.findById(demandId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan demand not found with id: " + demandId));

        loanDemand.setStatus(status);
        loanDemand.setApprovedAmount(approvedAmount);
        loanDemand.setReviewedOnDate(LocalDate.now().toString());

        return loanDemandRepository.save(loanDemand);
    }
}
