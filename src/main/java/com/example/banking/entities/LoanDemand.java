package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "loan_demands")
public class LoanDemand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private LocalClient client;

    private Double requestedAmount;
    private Double approvedAmount;
    private String purpose;

    @ElementCollection
    @CollectionTable(name = "loan_documents", joinColumns = @JoinColumn(name = "loan_demand_id"))
    @MapKeyColumn(name = "document_type")
    @Column(name = "document_name")
    private Map<String, String> documents;

    private String status; // Values: "Pending", "Approved", "Rejected"
    private String submittedOnDate;
    private String reviewedOnDate;
}
