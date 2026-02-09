package com.example.banking.entities;



import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
@Entity
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String enterpriseName;
    private String mobile1;
    private String mobile2;
    private String email1;
    private String email2;

    // Getters and Setters
}

