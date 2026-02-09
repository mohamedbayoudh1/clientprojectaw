package com.example.banking.repository;

import com.example.banking.entities.ScoringConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScoringConfigRepository extends JpaRepository<ScoringConfig, Long> {
}