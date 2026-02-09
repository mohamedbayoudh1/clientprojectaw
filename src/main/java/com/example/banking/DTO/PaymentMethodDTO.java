package com.example.banking.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentMethodDTO {
    private Long id;  // Adding the id field to the DTO
    private String type;
    private String cardNumber;
    private String cardHolder;
    private String expiryDate;

    // Constructors
    public PaymentMethodDTO() {}

    public PaymentMethodDTO(Long id, String type, String cardNumber, String cardHolder, String expiryDate) {
        this.id = id;
        this.type = type;
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
        this.expiryDate = expiryDate;
    }
}
