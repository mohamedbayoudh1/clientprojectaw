package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanProductRequestDTO {
    private String name;
    private String shortName;
    private String description;
    private Double principal;
    private Double minPrincipal;
    private Double maxPrincipal;
    private Integer numberOfRepayments;
    private Integer minNumberOfRepayments;
    private Integer maxNumberOfRepayments;
    private Integer repaymentEvery;
    private Double interestRatePerPeriod;
    private Double minInterestRatePerPeriod;
    private Double maxInterestRatePerPeriod;


}
