package com.example.banking.repository;

import com.example.banking.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {



    // Check if a user exists by email
    boolean existsByEmail(String email);

    // Check if a user exists by mobile
    boolean existsByMobile(String mobile);

    // Find a user by email
    Optional<User> findByEmail(String email);

    // Find a user by mobile
    Optional<User> findByMobile(String mobile);


    Optional<Object> findUserById(Long userId);
}
