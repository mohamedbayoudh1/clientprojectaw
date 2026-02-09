package com.example.banking.service;

import com.example.banking.DTO.LoanProductRequestDTO;
import com.example.banking.DTO.LoanProductResponseDTO;
import com.example.banking.entities.LoanProductEntity;
import com.example.banking.repository.LoanProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

@Service
public class LoanProductService {

    private static final Logger LOGGER = Logger.getLogger(LoanProductService.class.getName());

    private final String fineractUrl = "https://localhost:8443/fineract-provider/api/v1/loanproducts";
    private final String username = "mifos";
    private final String password = "password";
    private final String auth = username + ":" + password;
    private final LoanProductRepository loanProductRepository;

    @Autowired
    public LoanProductService(LoanProductRepository loanProductRepository) {
        this.loanProductRepository = loanProductRepository;
    }

    public LoanProductResponseDTO createLoanProduct(LoanProductRequestDTO requestDTO) {
        RestTemplate restTemplate = new RestTemplate();

        // Construct the request body
        Map<String, Object> fineractRequest = new HashMap<>();

        // Static fields (same as before)
        fineractRequest.put("currencyCode", "USD");
        fineractRequest.put("includeInBorrowerCycle", false);
        fineractRequest.put("useBorrowerCycle", false);
        fineractRequest.put("transactionProcessingStrategyCode", "mifos-standard-strategy");
        fineractRequest.put("locale", "en");
        fineractRequest.put("dateFormat", "dd MMMM yyyy");
        fineractRequest.put("digitsAfterDecimal", "2");
        fineractRequest.put("inMultiplesOf", "2");
        fineractRequest.put("paymentChannelToFundSourceMappings", new ArrayList<>());
        fineractRequest.put("feeToIncomeAccountMappings", new ArrayList<>());
        fineractRequest.put("isLinkedToFloatingInterestRates", false);
        fineractRequest.put("allowVariableInstallments", false);
        fineractRequest.put("installmentAmountInMultiplesOf", "1");
        fineractRequest.put("amortizationType", 1);
        fineractRequest.put("interestType", 0);
        fineractRequest.put("principalVariationsForBorrowerCycle", new ArrayList<>());
        fineractRequest.put("interestRateVariationsForBorrowerCycle", new ArrayList<>());
        fineractRequest.put("numberOfRepaymentVariationsForBorrowerCycle", new ArrayList<>());
        fineractRequest.put("multiDisburseLoan", false);
        fineractRequest.put("interestCalculationPeriodType", 1);
        fineractRequest.put("repaymentFrequencyType", 2);
        fineractRequest.put("interestRateFrequencyType", 2);
        fineractRequest.put("accountingRule", "1");
        fineractRequest.put("daysInYearType", 360);
        fineractRequest.put("daysInMonthType", 1);
        fineractRequest.put("isInterestRecalculationEnabled", false);
        fineractRequest.put("preClosureInterestCalculationStrategy", 1);

        // Dynamic fields from requestDTO
        fineractRequest.put("name", requestDTO.getName());
        fineractRequest.put("shortName", requestDTO.getShortName());
        fineractRequest.put("description", requestDTO.getDescription());
        fineractRequest.put("principal", requestDTO.getPrincipal());
        fineractRequest.put("minPrincipal", requestDTO.getMinPrincipal());
        fineractRequest.put("maxPrincipal", requestDTO.getMaxPrincipal());
        fineractRequest.put("numberOfRepayments", requestDTO.getNumberOfRepayments());
        fineractRequest.put("minNumberOfRepayments", requestDTO.getMinNumberOfRepayments());
        fineractRequest.put("maxNumberOfRepayments", requestDTO.getMaxNumberOfRepayments());
        fineractRequest.put("repaymentEvery", requestDTO.getRepaymentEvery());
        fineractRequest.put("interestRatePerPeriod", requestDTO.getInterestRatePerPeriod());
        fineractRequest.put("minInterestRatePerPeriod", requestDTO.getMinInterestRatePerPeriod());
        fineractRequest.put("maxInterestRatePerPeriod", requestDTO.getMaxInterestRatePerPeriod());

        try {
            // Create the HTTP entity
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(fineractRequest, createHeaders());

            // Send the POST request
            ResponseEntity<Map> response = restTemplate.exchange(fineractUrl, HttpMethod.POST, entity, Map.class);

            // Extract the resourceId from the response
            Long resourceId = ((Number) response.getBody().get("resourceId")).longValue();

            // Log success
            LOGGER.info("Loan product created successfully with resourceId: " + resourceId);

            // Save the loan product in the local database
            LoanProductEntity loanProductEntity = new LoanProductEntity();
            loanProductEntity.setFineractResourceId(resourceId);
            loanProductEntity.setName(requestDTO.getName());
            loanProductEntity.setShortName(requestDTO.getShortName());
            loanProductEntity.setDescription(requestDTO.getDescription());
            loanProductEntity.setPrincipal(requestDTO.getPrincipal());
            loanProductEntity.setMinPrincipal(requestDTO.getMinPrincipal());
            loanProductEntity.setMaxPrincipal(requestDTO.getMaxPrincipal());
            loanProductEntity.setNumberOfRepayments(requestDTO.getNumberOfRepayments());
            loanProductEntity.setRepaymentEvery(requestDTO.getRepaymentEvery());
            loanProductEntity.setInterestRatePerPeriod(requestDTO.getInterestRatePerPeriod());

            // Use the injected repository to save the entity
            loanProductRepository.save(loanProductEntity);

            // Return the response DTO
            LoanProductResponseDTO responseDTO = new LoanProductResponseDTO();
            responseDTO.setFineractResourceId(resourceId);
            responseDTO.setStatus("Loan product created successfully");
            return responseDTO;

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            LOGGER.severe("Error while communicating with Fineract API: " + e.getResponseBodyAsString());
            throw new RuntimeException("Error while communicating with Fineract API: " + e.getResponseBodyAsString());
        }
    }

    /**
     * Create headers for Fineract API requests.
     *
     * @return HttpHeaders with required fields
     */
    private HttpHeaders createHeaders() {
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        String authHeader = "Basic " + encodedAuth;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", authHeader);
        headers.set("Fineract-Platform-TenantId", "default");

        return headers;
    }

    /**
     * Fetch all loan products from the database.
     *
     * @return List of LoanProductResponseDTO objects representing all loan products.
     */
    public List<LoanProductResponseDTO> getAllLoanProducts() {
        List<LoanProductEntity> loanProductEntities = loanProductRepository.findAll();
        List<LoanProductResponseDTO> responseDTOs = new ArrayList<>();

        for (LoanProductEntity entity : loanProductEntities) {
            LoanProductResponseDTO responseDTO = new LoanProductResponseDTO();
            responseDTO.setFineractResourceId(entity.getFineractResourceId());
            responseDTO.setName(entity.getName());
            responseDTO.setShortName(entity.getShortName());
            responseDTO.setDescription(entity.getDescription());
            responseDTO.setPrincipal(entity.getPrincipal());
            responseDTO.setMinPrincipal(entity.getMinPrincipal());
            responseDTO.setMaxPrincipal(entity.getMaxPrincipal());
            responseDTO.setNumberOfRepayments(entity.getNumberOfRepayments());
            responseDTO.setRepaymentEvery(entity.getRepaymentEvery());
            responseDTO.setMinNumberOfRepayments(entity.getMinNumberOfRepayments());
            responseDTO.setMaxNumberOfRepayments(entity.getMaxNumberOfRepayments());
            responseDTO.setInterestRatePerPeriod(entity.getInterestRatePerPeriod());
            responseDTO.setMinInterestRatePerPeriod(entity.getMinInterestRatePerPeriod());
            responseDTO.setMaxInterestRatePerPeriod(entity.getMaxInterestRatePerPeriod());
            responseDTOs.add(responseDTO);
        }

        return responseDTOs;
    }
}
