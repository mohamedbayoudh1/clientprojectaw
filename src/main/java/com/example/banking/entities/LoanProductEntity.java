package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "loan_products")
public class LoanProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Local database ID

    @Column(name = "fineract_resource_id", unique = true, nullable = false)
    private Long fineractResourceId; // Resource ID from Fineract

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "short_name", nullable = false)
    private String shortName;

    @Column(name = "description")
    private String description;

    @Column(name = "principal", nullable = false)
    private Double principal;

    @Column(name = "min_principal")
    private Double minPrincipal;

    @Column(name = "max_principal")
    private Double maxPrincipal;

    @Column(name = "number_of_repayments")
    private Integer numberOfRepayments;

    @Column(name = "min_number_of_repayments")
    private Integer minNumberOfRepayments;

    @Column(name = "max_number_of_repayments")
    private Integer maxNumberOfRepayments;

    @Column(name = "repayment_every")
    private Integer repaymentEvery;

    @Column(name = "interest_rate_per_period")
    private Double interestRatePerPeriod;

    @Column(name = "min_interest_rate_per_period")
    private Double minInterestRatePerPeriod;

    @Column(name = "max_interest_rate_per_period")
    private Double maxInterestRatePerPeriod;

    // Lombok @Data provides Getters and Setters. If customization is needed, you can still define them explicitly below.
}
