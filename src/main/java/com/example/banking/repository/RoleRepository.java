package com.example.banking.repository;

import com.example.banking.entities.Roleentitie;
import com.example.banking.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List; // Import for List
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Roleentitie, Long> {

    default Optional<Roleentitie> findRoleById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Role ID cannot be null");
        }
        return findById(id);
    }

    @Query("SELECT u FROM User u JOIN u.roles r WHERE r.name = :roleName")
    List<User> findByName(@Param("roleName") String roleName);

}
