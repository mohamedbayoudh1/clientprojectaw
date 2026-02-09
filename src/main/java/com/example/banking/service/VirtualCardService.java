package com.example.banking.service;

import com.example.banking.DTO.VirtualCardResponse;
import com.example.banking.entities.VirtualCard;
import com.example.banking.repository.VirtualCardRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VirtualCardService {

    private final VirtualCardRepository virtualCardRepository;

    @Autowired
    public VirtualCardService(VirtualCardRepository virtualCardRepository) {
        this.virtualCardRepository = virtualCardRepository;
    }
 
    @Transactional
    public void activateCardByClientId(Long clientId) {
        VirtualCard virtualCard = virtualCardRepository.findByClient_Id(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Virtual card not found for client ID: " + clientId));

        if (virtualCard.isActivated()) {
            throw new IllegalStateException("Virtual card is already activated.");
        }

        virtualCard.setActivated(true);
        virtualCardRepository.save(virtualCard);
    }

    /**
     * Distribute loan amount to a virtual card.
     *
     * @param virtualCardId ID of the virtual card
     * @param loanAmount    Amount to distribute
     */
    @Transactional
    public void distributeLoan(Long virtualCardId, double loanAmount) {
        VirtualCard virtualCard = virtualCardRepository.findById(virtualCardId)
                .orElseThrow(() -> new IllegalArgumentException("Virtual card not found for ID: " + virtualCardId));

        if (!virtualCard.isActivated()) {
            throw new IllegalStateException("Virtual card is not activated.");
        }

        virtualCard.deposit(loanAmount);
        virtualCardRepository.save(virtualCard);
    }

    /**
     * Withdraw funds from a virtual card.
     *
     * @param virtualCardId ID of the virtual card
     * @param amount        Amount to withdraw
     */
    @Transactional
    public void withdrawFunds(Long virtualCardId, double amount) {
        VirtualCard virtualCard = virtualCardRepository.findById(virtualCardId)
                .orElseThrow(() -> new IllegalArgumentException("Virtual card not found for ID: " + virtualCardId));

        if (virtualCard.getBalance() < amount) {
            throw new IllegalStateException("Insufficient funds in the virtual card.");
        }

        virtualCard.withdraw(amount);
        virtualCardRepository.save(virtualCard);
    }

    /**
     * Check the balance of a virtual card.
     *
     * @param virtualCardId ID of the virtual card
     * @return Current balance of the virtual card
     */
    @Transactional
    public double checkBalance(Long virtualCardId) {
        VirtualCard virtualCard = virtualCardRepository.findById(virtualCardId)
                .orElseThrow(() -> new IllegalArgumentException("Virtual card not found for ID: " + virtualCardId));
        return virtualCard.getBalance();
    }


    @Transactional(readOnly = true)
    public VirtualCardResponse getCardByClientId(Long clientId) {
        VirtualCard virtualCard = virtualCardRepository.findByClient_Id(clientId)  // Using the updated method
                .orElseThrow(() -> new IllegalArgumentException("Virtual card not found for client ID: " + clientId));

        // Map entity to DTO
        return new VirtualCardResponse(
                virtualCard.getId(),
                virtualCard.getCardNumber(),
                virtualCard.getCardHolder(),
                virtualCard.getBalance(),
                virtualCard.isActivated(),
                virtualCard.getClientId()
        );
    }
}
