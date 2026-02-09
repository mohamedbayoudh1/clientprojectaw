package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;


import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class BusinessLoanDemand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String businessName;

    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String businessType;

    @Column(nullable = false)
    private int yearsFounded;

    @Column(nullable = false)
    private double annualRevenue;

    @Column(nullable = false)
    private double loanAmount;

    @Column(nullable = false)
    private String loanPurpose;

    @Column(nullable = false)
    private String businessRegistration;

    @Column(nullable = false)
    private String financialStatements;

    @Column(nullable = false)
    private String taxReturns;

    @Column(nullable = false)
    private String bankStatements;

    @Column(nullable = false)
    private String businessPlan;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private LocalClient client;

    @Column(name = "fineract_client_id", nullable = false)
    private Long fineractClientId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DemandStatus status = DemandStatus.ACTIVE;

    @Column(nullable = false)
    private boolean isDisbursed = false;

    @CreationTimestamp
    @Column(name = "submission_date", nullable = false, updatable = false)
    private LocalDateTime submissionDate;

    @Column(name = "approved_date")
    private LocalDateTime approvedDate;

    @Column(name = "disbursed_date")
    private LocalDateTime disbursedDate;

    public enum DemandStatus {
        ACTIVE, PENDING, INACTIVE, APPROVED, DISAPPROVED
    }

    public void approve() {
        this.status = DemandStatus.APPROVED;
        this.approvedDate = LocalDateTime.now(); // Set the approved date
    }

    public void disburse() {
        if (this.status == DemandStatus.APPROVED) {
            this.isDisbursed = true;
            this.disbursedDate = LocalDateTime.now(); // Set the disbursed date
        } else {
            throw new IllegalStateException("Loan must be approved before disbursement.");
        }
    }
}
