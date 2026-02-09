package com.example.banking.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String content;

    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false) // Ensures the column is named 'user_id'
    @JsonIgnore
    private User user;

    @Transient
    private Long userId;

    public Long getUserId() {
        return this.user != null ? this.user.getId() : userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
