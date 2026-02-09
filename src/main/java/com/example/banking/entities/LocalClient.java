package com.example.banking.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "clients")
public class LocalClient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String activationDate;
    private String submittedOnDate;
    private boolean active;
    private String externalId;
    private Long fineractClientId;
    private String firstname;
    private String lastname;
    private String FaceToken;

    private String emailAddress;
    private String mobileNo;
    private int score;
    private int officeId;

    @JsonIgnore
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<PaymentMethod> paymentMethods;

    @JsonManagedReference
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BusinessloanApp> loanDemands;

    @JsonManagedReference
    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private VirtualCard virtualCard;

    @JsonManagedReference
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets;

    public LocalClient(Long fineractClientId) {
        this.fineractClientId = fineractClientId;
    }

    public void setPaymentMethods(List<PaymentMethod> paymentMethods) {
        this.paymentMethods = paymentMethods;
    }

    /**
     * Check if the client has any active loan demands.
     */
    public boolean hasActiveLoanDemand() {
        return loanDemands.stream()
                .anyMatch(demand -> demand.getStatus() == BusinessloanApp.DemandStatus.ACTIVE);
    }
}
