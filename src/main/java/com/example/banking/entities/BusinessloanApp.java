package com.example.banking.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "business_loan_demands")
public class BusinessloanApp {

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

    @JsonBackReference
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

    public enum DemandStatus {
        ACTIVE, PENDING, INACTIVE, APPROVED, DISAPPROVED
    }
}
