package com.example.banking.repository;


import com.example.banking.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Find all transactions by virtual card ID
    List<Transaction> findByVirtualCardId(Long virtualCardId);

    // Find transactions by type (DEPOSIT, WITHDRAW)
    List<Transaction> findByVirtualCardIdAndType(Long virtualCardId, String type);
}

