package com.example.banking.repository;

import com.example.banking.entities.LoanDemand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanDemandRepository extends JpaRepository<LoanDemand, Long> {
    List<LoanDemand> findByClientId(Long clientId);
}