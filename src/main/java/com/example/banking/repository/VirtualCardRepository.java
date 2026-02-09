package com.example.banking.repository;

import com.example.banking.entities.VirtualCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VirtualCardRepository extends JpaRepository<VirtualCard, Long> {

    // Find a card by card number
    Optional<VirtualCard> findByCardNumber(String cardNumber);

    // Find a card by client ID

    Optional<VirtualCard> findByClient_Id(Long clientId);

    // Check if a card number exists
    boolean existsByCardNumber(String cardNumber);
}
