package com.example.banking.service;

import com.example.banking.DTO.PaymentMethodDTO;
import com.example.banking.entities.LocalClient;
import com.example.banking.entities.PaymentMethod;
import com.example.banking.repository.PaymentMethodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentMethodService {

    @Autowired
    private PaymentMethodRepository paymentMethodRepository;

    public PaymentMethod saveCardPaymentMethod(LocalClient client, String cardNumber, String cardHolder, String expiryDate, String cvv) {
        PaymentMethod paymentMethod = PaymentMethod.builder()
                .client(client)
                .type("card")
                .cardNumber(cardNumber)
                .cardHolder(cardHolder)
                .expiryDate(expiryDate)
                .cvv(cvv)
                .build();
        return paymentMethodRepository.save(paymentMethod);
    }

    public List<PaymentMethod> getAllPaymentMethods() {
        return paymentMethodRepository.findAll();
    }

    public List<PaymentMethodDTO> getPaymentMethodsByClientId(Long clientId) {
        List<PaymentMethod> paymentMethods = paymentMethodRepository.findByClientId(clientId);
        return paymentMethods.stream()
                .map(paymentMethod -> new PaymentMethodDTO(
                        paymentMethod.getId(),
                        paymentMethod.getType(),
                        maskCardNumber(paymentMethod.getCardNumber()),
                        paymentMethod.getCardHolder(),
                        paymentMethod.getExpiryDate()
                ))
                .collect(Collectors.toList());
    }

    public PaymentMethod modifyPaymentMethod(Long paymentMethodId, String cardNumber, String cardHolder, String expiryDate, String cvv) {
        Optional<PaymentMethod> paymentMethodOptional = paymentMethodRepository.findById(paymentMethodId);

        if (paymentMethodOptional.isPresent()) {
            PaymentMethod paymentMethod = paymentMethodOptional.get();
            paymentMethod.setCardNumber(cardNumber);
            paymentMethod.setCardHolder(cardHolder);
            paymentMethod.setExpiryDate(expiryDate);
            paymentMethod.setCvv(cvv);
            return paymentMethodRepository.save(paymentMethod);
        }

        return null;
    }


    public boolean deletePaymentMethod(Long paymentMethodId) {
        if (paymentMethodRepository.existsById(paymentMethodId)) {
            paymentMethodRepository.deleteById(paymentMethodId);
            return true;
        }
        return false;
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return cardNumber;
        }
        String visiblePart = cardNumber.substring(0, 4);
        String maskedPart = cardNumber.substring(4).replaceAll("\\d", "*");
        return visiblePart + maskedPart;
    }

}
