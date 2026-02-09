package com.example.banking.repository;

import com.example.banking.entities.Email;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmailRepository extends JpaRepository<Email, Long> {
    List<Email> findByRecipient(String recipient);
    List<Email> findBySender(String sender);
}
