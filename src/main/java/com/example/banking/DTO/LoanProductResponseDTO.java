package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanProductResponseDTO {

    private Long fineractResourceId;
    private String status;
    private String name;
    private String shortName;
    private String description;
    private Double principal;
    private Double minPrincipal;
    private Double maxPrincipal;
    private Integer numberOfRepayments;
    private Integer maxNumberOfRepayments; // Fixed type to Integer
    private Integer minNumberOfRepayments; // Fixed type to Integer
    private Integer repaymentEvery;
    private Double interestRatePerPeriod;
    private Double maxInterestRatePerPeriod;
    private Double minInterestRatePerPeriod;



}
