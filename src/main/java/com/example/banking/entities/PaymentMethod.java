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
@Table(name = "payment_methods")
public class PaymentMethod {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // e.g., "card"

    private String cardNumber;
    private String cardHolder;
    private String expiryDate;
    private String cvv;
    private boolean selected=true;
    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "client_id")
    private LocalClient client;
}
