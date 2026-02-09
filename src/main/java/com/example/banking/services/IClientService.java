package com.example.banking.services;

import com.example.banking.entities.LocalClient;
import java.util.Optional;

public interface IClientService {

    // Method signature to find a client by ID
    Optional<LocalClient> findCLIENTById(Long clientId);
}
