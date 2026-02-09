package com.example.banking.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "virtual_card_id", nullable = false)
    private VirtualCard virtualCard;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String type; // "DEPOSIT", "WITHDRAW", etc.

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public Transaction() {}

    public Transaction(VirtualCard virtualCard, double amount, String type) {
        this.virtualCard = virtualCard;
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }
}
