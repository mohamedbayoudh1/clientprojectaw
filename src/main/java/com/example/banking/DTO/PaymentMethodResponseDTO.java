package com.example.banking.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentMethodResponseDTO {
    private Long id;
    private String type;
    private String details;  // This can be card number (masked) or PayPal email
}
