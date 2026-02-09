package com.example.banking.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private boolean completed;
    private Date dueDate;
    private String priority;
    private int progress;
    private int duration;
    private boolean workingOnIt;

    // Relationship with User

    @ManyToOne
    @JoinColumn(name = "assigned_user_id")
    private User assignedUser;


}
