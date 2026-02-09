package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Automatically generate ID
    private Long id;

    private String message;
    private String sender;
    private Date timestamp;

    @Column(name = "user_id", nullable = false) // Map the foreign key without a JPA relationship
    private Long userId;

    // Getters and setters for the fields, including timestamp
}
