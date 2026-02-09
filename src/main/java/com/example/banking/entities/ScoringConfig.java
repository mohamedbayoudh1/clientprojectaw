package com.example.banking.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import lombok.Getter;

@Getter
@Entity
public class ScoringConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String criterion; // e.g., "age", "income", "education"

    @Column(name = "condition_statement")  // Renamed 'condition' to 'condition_statement'
    private String conditionStatement; // e.g., "age >= 18 && age <= 25"

    private int score;        // Score to add if condition is met

    // Default constructor
    public ScoringConfig() {}

    // Constructor with fields
    public ScoringConfig(String criterion, String conditionStatement, int score) {
        this.criterion = criterion;
        this.conditionStatement = conditionStatement;
        this.score = score;
    }

    @Override
    public String toString() {
        return "ScoringConfig{" +
                "id=" + id +
                ", criterion='" + criterion + '\'' +
                ", conditionStatement='" + conditionStatement + '\'' +
                ", score=" + score +
                '}';
    }
}
