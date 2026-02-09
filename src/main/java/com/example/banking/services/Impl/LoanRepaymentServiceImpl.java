package com.example.banking.services.Impl;

import com.example.banking.DTO.LoanrepayPeriodDTO;
import com.example.banking.services.ILoanrepayService;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Base64;

@Service
public class LoanRepaymentServiceImpl implements ILoanrepayService {
    private final RestTemplate restTemplate;

    // Fineract API Credentials and Base URL
    private final String baseUrl = "https://localhost:8443/fineract-provider/api/v1";
    private final String username = "mifos";
    private final String password = "password";

    public LoanRepaymentServiceImpl() {
        this.restTemplate = new RestTemplate();
    }

    @Override
    public LoanrepayPeriodDTO getLoanDetails(String loanId) {
        String url = baseUrl + "/loans/" + loanId + "?associations=all&exclude=guarantors,futureSchedule";

        // Encode credentials for Basic Authentication
        String auth = Base64.getEncoder().encodeToString((username + ":" + password).getBytes());

        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Fineract-Platform-TenantId", "default");
        headers.set("Authorization", "Basic " + auth);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            // Fetch response from the Fineract API
            ResponseEntity<LoanrepayPeriodDTO> response = restTemplate.exchange(
                    url, HttpMethod.GET, entity, LoanrepayPeriodDTO.class);

            // Return the full loan details DTO or null if the response body is null
            return response.getBody();
        } catch (Exception e) {
            // Log the error and return null
            System.err.println("Error fetching loan details: " + e.getMessage());
            return null;
        }
    }
}