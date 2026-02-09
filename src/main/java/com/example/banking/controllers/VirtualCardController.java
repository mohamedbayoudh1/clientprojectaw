package com.example.banking.controllers;

import com.example.banking.DTO.VirtualCardResponse;
import com.example.banking.service.VirtualCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/vcards")
public class VirtualCardController {

    @Autowired
    private VirtualCardService virtualCardService;

    @PostMapping("/{id}/loan")
    public ResponseEntity<String> distributeLoan(@PathVariable Long id, @RequestParam double amount) {
        virtualCardService.distributeLoan(id, amount);
        return ResponseEntity.ok("Loan amount credited to virtual card.");
    }

    @PostMapping("/{id}/withdraw")
    public ResponseEntity<String> withdrawFunds(@PathVariable Long id, @RequestParam double amount) {
        virtualCardService.withdrawFunds(id, amount);
        return ResponseEntity.ok("Funds withdrawn successfully.");
    }

    @GetMapping("/{id}/balance")
    public ResponseEntity<Double> checkBalance(@PathVariable Long id) {
        double balance = virtualCardService.checkBalance(id);
        return ResponseEntity.ok(balance);
    }


    @GetMapping("/client/{clientId}")
    public VirtualCardResponse getCardByClientId(@PathVariable Long clientId) {
        return virtualCardService.getCardByClientId(clientId);
    }
    @PutMapping("/activate/{clientId}")
    public ResponseEntity<String> activateCardByClientId(@PathVariable Long clientId) {
        virtualCardService.activateCardByClientId(clientId);
        return ResponseEntity.ok("Virtual card activated for client ID: " + clientId);
    }
}

