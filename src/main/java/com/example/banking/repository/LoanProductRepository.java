package com.example.banking.repository;


import com.example.banking.entities.LoanProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanProductRepository extends JpaRepository<LoanProductEntity, Long> {
}