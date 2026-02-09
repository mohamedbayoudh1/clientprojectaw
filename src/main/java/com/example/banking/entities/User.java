package com.example.banking.entities;

import com.example.banking.enums.UserStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.List;

@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String mobile;

    private String country;
    private String city;
    private String state;
    private String address;
    private String zip;
    private String dateOfBirth; // Consider using LocalDate for better date handling


    @Enumerated(EnumType.STRING)
    private UserStatus status;

    @Column(nullable = false)
    private Boolean emailVerified = false;

    @JsonIgnore
    @OneToMany(mappedBy = "assignedUser", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> assignedTasks;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore // Prevent infinite recursion when serializing JSON
    private List<Note> notes;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )


    private Set<Roleentitie> roles = new HashSet<>();

    // Utility method to add a single role
    public void setRole(Roleentitie role) {
        this.roles.clear();
        this.roles.add(role);
    }

    // Utility method to check role existence
    public boolean hasRole(String roleName) {
        return this.roles.stream().anyMatch(role -> role.getName().equalsIgnoreCase(roleName));
    }

    // Validate user presence based on email or mobile
    public boolean isPresent() {
        return (this.email != null && !this.email.isEmpty()) || (this.mobile != null && !this.mobile.isEmpty());
    }

    public Boolean isEmailVerified() {
        return emailVerified;
    }


}
