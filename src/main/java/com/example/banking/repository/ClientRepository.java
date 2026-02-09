package com.example.banking.repository;

import com.example.banking.entities.LocalClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<LocalClient, Long> {
    List<LocalClient> findAll();
}