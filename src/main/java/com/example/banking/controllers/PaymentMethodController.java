package com.example.banking.controllers;

import com.example.banking.DTO.PaymentMethodDTO;
import com.example.banking.DTO.PaymentMethodResponseDTO;
import com.example.banking.entities.LocalClient;
import com.example.banking.entities.PaymentMethod;
import com.example.banking.service.LocalClientService;
import com.example.banking.service.PaymentMethodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodController {

    @Autowired
    private LocalClientService localClientService;

    @Autowired
    private PaymentMethodService paymentMethodService;

    @PostMapping("/add-payment-method")
    public ResponseEntity<PaymentMethodResponseDTO> addPaymentMethod(@RequestBody Map<String, Object> paymentData) {
        Long clientId = Long.valueOf(paymentData.get("clientId").toString());
        LocalClient client = localClientService.findClientById(clientId);

        PaymentMethod savedPaymentMethod = paymentMethodService.saveCardPaymentMethod(
                client,
                paymentData.get("cardNumber").toString(),
                paymentData.get("cardHolder").toString(),
                paymentData.get("expiryDate").toString(),
                paymentData.get("cvv").toString()
        );

        String details = "**** **** **** " + savedPaymentMethod.getCardNumber().substring(savedPaymentMethod.getCardNumber().length() - 4);
        PaymentMethodResponseDTO responseDTO = new PaymentMethodResponseDTO(
                savedPaymentMethod.getId(),
                savedPaymentMethod.getType(),
                details
        );
        return ResponseEntity.ok(responseDTO);
    }

    @GetMapping
    public List<PaymentMethod> getAllPaymentMethods() {
        return paymentMethodService.getAllPaymentMethods();
    }

    @GetMapping("/client/{clientId}")
    public List<PaymentMethodDTO> getPaymentMethodsByClientId(@PathVariable Long clientId) {
        return paymentMethodService.getPaymentMethodsByClientId(clientId);
    }

    @PutMapping("/modify/{paymentMethodId}")
    public PaymentMethod modifyPaymentMethod(
            @PathVariable Long paymentMethodId,
            @RequestBody PaymentMethodDTO updatedPaymentMethod) {

        // Call the service method to modify the payment method
        return paymentMethodService.modifyPaymentMethod(
                paymentMethodId,
                updatedPaymentMethod.getCardNumber(),
                updatedPaymentMethod.getCardHolder(),
                updatedPaymentMethod.getExpiryDate(),
                updatedPaymentMethod.getCardNumber()
        );
    }

    // Delete a payment method (card) by ID
    @DeleteMapping("/delete/{paymentMethodId}")
    public String deletePaymentMethod(@PathVariable Long paymentMethodId) {
        boolean isDeleted = paymentMethodService.deletePaymentMethod(paymentMethodId);
        if (isDeleted) {
            return "Payment method deleted successfully";
        } else {
            return "Payment method not found";
        }
    }
}
