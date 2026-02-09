package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String date; // Stored as a string in format "yyyy-MM-dd"

    @Column(nullable = false)
    private String time; // Stored as a string in format "HH:mm"

    private String description;
    private String organizer;
    private String location;
    private String type; // E.g., "Meeting", "Workshop", etc.
}
