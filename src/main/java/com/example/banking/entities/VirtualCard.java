package com.example.banking.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "virtual_cards")
public class VirtualCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 16)
    private String cardNumber;

    @Column(nullable = false)
    private String cardHolder;

    @Column(nullable = false)
    private double balance = 80000.00;

    @Column(nullable = false)
    private boolean activated = false;

    @JsonBackReference
    @OneToOne
    @JoinColumn(name = "client_id", nullable = false)
    private LocalClient client;

    @JsonManagedReference
    @OneToMany(mappedBy = "virtualCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Transaction> transactions = new ArrayList<>();

    @PrePersist
    private void generateCardNumber() {
        if (this.cardNumber == null) {
            this.cardNumber = generateUniqueCardNumber();
        }
    }

    private String generateUniqueCardNumber() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        this.balance += amount;
        addTransaction(amount, "DEPOSIT");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        this.balance -= amount;
        addTransaction(amount, "WITHDRAW");
    }

    private void addTransaction(double amount, String type) {
        Transaction transaction = new Transaction(this, amount, type);
        this.transactions.add(transaction);
    }

    public Long getClientId() {
        return client != null ? client.getId() : null;
    }
}
