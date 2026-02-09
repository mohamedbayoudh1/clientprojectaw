package com.example.banking.service;

import com.example.banking.DTO.BusinessLoanDemandRequest;
import com.example.banking.DTO.LoanDemandStatusDTO;
import com.example.banking.entities.BusinessLoanDemand;
import com.example.banking.entities.LocalClient;
import com.example.banking.repository.BusinessLoanDemandRepository;
import com.example.banking.repository.LocalClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BusinessLoanDemandService {

    @Autowired
    private BusinessLoanDemandRepository businessLoanDemandRepository;

    @Autowired
    private LocalClientRepository localClientRepository;

    // Create a new business loan demand
    public BusinessLoanDemand createBusinessLoanDemand(BusinessLoanDemandRequest request) {
        BusinessLoanDemand loanDemand = new BusinessLoanDemand();
        loanDemand.setBusinessName(request.getBusinessName());
        loanDemand.setRegistrationNumber(request.getRegistrationNumber());
        loanDemand.setEmail(request.getEmail());
        loanDemand.setPhone(request.getPhone());
        loanDemand.setBusinessType(request.getBusinessType());
        loanDemand.setYearsFounded(request.getYearsFounded());
        loanDemand.setAnnualRevenue(request.getAnnualRevenue());
        loanDemand.setLoanAmount(request.getLoanAmount());
        loanDemand.setLoanPurpose(request.getLoanPurpose());
        loanDemand.setBusinessRegistration(request.getBusinessRegistration());
        loanDemand.setFinancialStatements(request.getFinancialStatements());
        loanDemand.setTaxReturns(request.getTaxReturns());
        loanDemand.setBankStatements(request.getBankStatements());
        loanDemand.setBusinessPlan(request.getBusinessPlan());

        // Set the client
        Optional<LocalClient> clientOptional = localClientRepository.findById(request.getClientId());
        if (clientOptional.isPresent()) {
            loanDemand.setClient(clientOptional.get());
        } else {
            throw new RuntimeException("Client not found with ID: " + request.getClientId());
        }

        // Set the Fineract client ID
        loanDemand.setFineractClientId(request.getFineractClientId());

        // Set the status to ACTIVE by default
        loanDemand.setStatus(BusinessLoanDemand.DemandStatus.ACTIVE);

        // Set submission date to current time
        loanDemand.setSubmissionDate(LocalDateTime.now());

        // Set if the loan is disbursed (default to false)
        loanDemand.setDisbursed(false);

        // Save and return the loan demand
        return businessLoanDemandRepository.save(loanDemand);
    }

    // Get all business loan demands
    public List<BusinessLoanDemand> getAllBusinessLoanDemands() {
        return businessLoanDemandRepository.findAll();
    }

    // Get a business loan demand by ID
    public BusinessLoanDemand getBusinessLoanDemandById(Long id) {
        return businessLoanDemandRepository.findById(id).orElse(null);
    }

    // Update a business loan demand
    public BusinessLoanDemand updateBusinessLoanDemand(Long id, BusinessLoanDemandRequest request) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            BusinessLoanDemand loanDemand = loanDemandOptional.get();
            loanDemand.setBusinessName(request.getBusinessName());
            loanDemand.setRegistrationNumber(request.getRegistrationNumber());
            loanDemand.setEmail(request.getEmail());
            loanDemand.setPhone(request.getPhone());
            loanDemand.setBusinessType(request.getBusinessType());
            loanDemand.setYearsFounded(request.getYearsFounded());
            loanDemand.setAnnualRevenue(request.getAnnualRevenue());
            loanDemand.setLoanAmount(request.getLoanAmount());
            loanDemand.setLoanPurpose(request.getLoanPurpose());
            loanDemand.setBusinessRegistration(request.getBusinessRegistration());
            loanDemand.setFinancialStatements(request.getFinancialStatements());
            loanDemand.setTaxReturns(request.getTaxReturns());
            loanDemand.setBankStatements(request.getBankStatements());
            loanDemand.setBusinessPlan(request.getBusinessPlan());

            // Set the Fineract client ID and status again (if needed)
            loanDemand.setFineractClientId(request.getFineractClientId());
            loanDemand.setStatus(BusinessLoanDemand.DemandStatus.valueOf(request.getStatus()));

            return businessLoanDemandRepository.save(loanDemand);
        }
        return null;
    }

    // Approve a business loan demand
    public BusinessLoanDemand approveLoanDemand(Long id) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            BusinessLoanDemand loanDemand = loanDemandOptional.get();
            loanDemand.setStatus(BusinessLoanDemand.DemandStatus.APPROVED);
            loanDemand.setApprovedDate(LocalDateTime.now()); // Set approved date
            return businessLoanDemandRepository.save(loanDemand);
        }
        return null;
    }

    // Disburse a business loan demand
    public BusinessLoanDemand disburseLoan(Long id) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            BusinessLoanDemand loanDemand = loanDemandOptional.get();
            loanDemand.setDisbursed(true);
            loanDemand.setDisbursedDate(LocalDateTime.now()); // Set disbursed date
            return businessLoanDemandRepository.save(loanDemand);
        }
        return null;
    }

    // Get demands by client ID
    public List<BusinessLoanDemand> getDemandsByClientId(Long clientId) {
        return businessLoanDemandRepository.findByClient_Id(clientId);
    }

    // Disapprove a business loan demand
    public BusinessLoanDemand disapproveLoanDemand(Long id) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            BusinessLoanDemand loanDemand = loanDemandOptional.get();
            loanDemand.setStatus(BusinessLoanDemand.DemandStatus.DISAPPROVED);
            return businessLoanDemandRepository.save(loanDemand);
        }
        return null;
    }

    // Get loan demand status by client ID
    public List<LoanDemandStatusDTO> getLoanDemandStatusByClientId(Long clientId) {
        List<BusinessLoanDemand> loanDemands = businessLoanDemandRepository.findByClient_Id(clientId);

        return loanDemands.stream().map(loanDemand -> {
            LoanDemandStatusDTO statusDTO = new LoanDemandStatusDTO();
            statusDTO.setLoanDemandId(loanDemand.getId());
            statusDTO.setLoanPurpose(loanDemand.getLoanPurpose());
            statusDTO.setBusinessName(loanDemand.getBusinessName());
            statusDTO.setBusinessType(loanDemand.getBusinessType());
            statusDTO.setLoanAmount(loanDemand.getLoanAmount());
            statusDTO.setStatus(loanDemand.getStatus().name());
            statusDTO.setSubmissionDate(String.valueOf(loanDemand.getSubmissionDate())); // Map submission date
            return statusDTO;
        }).collect(Collectors.toList());
    }

    // Delete a business loan demand
    public boolean deleteBusinessLoanDemand(Long id) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            businessLoanDemandRepository.delete(loanDemandOptional.get());
            return true;
        }
        return false;
    }

    public BusinessLoanDemand changeLoanDemandStatus(Long id, BusinessLoanDemand.DemandStatus newStatus) {
        Optional<BusinessLoanDemand> loanDemandOptional = businessLoanDemandRepository.findById(id);
        if (loanDemandOptional.isPresent()) {
            BusinessLoanDemand loanDemand = loanDemandOptional.get();
            loanDemand.setStatus(newStatus);
            return businessLoanDemandRepository.save(loanDemand);
        }
        return null;
    }


}
