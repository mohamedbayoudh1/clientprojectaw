package com.example.banking.repository;

import com.example.banking.entities.LoanRepaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepaymentRepository extends JpaRepository<LoanRepaymentEntity, Long> {
}

