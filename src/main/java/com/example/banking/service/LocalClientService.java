package com.example.banking.service;

import com.example.banking.entities.LocalClient;
import com.example.banking.repository.LocalClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LocalClientService {

    @Autowired
    private LocalClientRepository localClientRepository;

    public LocalClient findOrCreateClient(Long fineractClientId) {
        return localClientRepository.findByFineractClientId(fineractClientId)
                .orElseGet(() -> {
                    LocalClient newClient = new LocalClient();
                    newClient.setFineractClientId(fineractClientId);
                    return localClientRepository.save(newClient);
                });
    }

    public LocalClient findClientById(Long clientId) {
        return localClientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found with id: " + clientId));
    }
}
