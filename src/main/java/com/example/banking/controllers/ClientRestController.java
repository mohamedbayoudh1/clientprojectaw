package com.example.banking.controllers;

import com.example.banking.DTO.ClientAccountLoanResponse;
import com.example.banking.entities.ClientData;
import com.example.banking.entities.LocalClient;
import com.example.banking.exceptions.UserNotFoundException;
import com.example.banking.services.Impl.ClientServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("client")
@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ClientRestController {

    private final ClientServiceImpl clientService;

    @Operation(summary = "Get all clients", description = "Retrieve a list of all clients.")
    @GetMapping("/clients")
    public String getClients() {
        return clientService.getClients();
    }
    @GetMapping("/{clientId}/loan-accounts")
    public ResponseEntity<List<ClientAccountLoanResponse>> getClientLoanAccounts(@PathVariable Long clientId) {
        List<ClientAccountLoanResponse> loanAccounts = clientService.getClientLoanAccounts(clientId);
        return ResponseEntity.ok(loanAccounts);
    }
    @Operation(summary = "Get clients from local database", description = "Fetch clients from the local database.")
    @GetMapping("/localClients")
    public ResponseEntity<String> getClientsFromLocalDatabase() {
        try {
            String localClients = clientService.getClientsFromLocalDatabase();
            return ResponseEntity.ok(localClients);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error fetching clients from the local database: " + e.getMessage());
        }
    }

    @Operation(summary = "Update client details", description = "Update client details such as score and active status.")
    @PutMapping("/{clientId}/updateDetails")
    public ResponseEntity<String> updateClientDetails(@PathVariable Long clientId,
                                                      @RequestParam int score,
                                                      @RequestParam boolean active) {
        try {
            String result = clientService.updateClientDetails(clientId, score, active);
            return ResponseEntity.ok(result);
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating client details");
        }
    }

    @Operation(summary = "Add a new client", description = "Add a new client to the system.")
    @PostMapping("/addClient")
    public String addClient(@RequestBody ClientData clientData) {
        return clientService.addClient(clientData);
    }

    @Operation(summary = "Retrieve client by Fineract ID", description = "Retrieve a client using their Fineract ID from the local database.")
    @GetMapping("retreiveClientByFineractId/{fineractClientId}")
    public LocalClient retreiveClientByFineractIdFromLocalDateBase(@PathVariable Long fineractClientId) {
        return clientService.retreiveClientByFineractIdFromLocalDateBase(fineractClientId);
    }

    @Operation(summary = "Retrieve client by email", description = "Retrieve a client using their email address.")
    @GetMapping("retreiveClientByEmail/{emailAdress}")
    public LocalClient retreiveClientByEmail(@PathVariable String emailAdress) {
        return clientService.retreiveClientByEmail(emailAdress);
    }

    @Operation(summary = "Modify client data", description = "Modify client data by providing the new details.")
    @PutMapping("/{clientId}")
    public ResponseEntity<String> modifyClient(@PathVariable Long clientId, @RequestBody ClientData clientData) {
        try {
            String result = clientService.modifyClient(clientId, clientData);

            if (result.contains("Error")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(result);
            }
            return ResponseEntity.ok(result);
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error modifying client data");
        }
    }

    @Operation(summary = "Set office ID for client", description = "Set a new office ID for the client.")
    @PutMapping("/{clientId}/office-id")
    public ResponseEntity<String> setOfficeId(@PathVariable Long clientId, @RequestParam int officeId) {
        try {
            clientService.setOfficeId(clientId, officeId);
            return ResponseEntity.ok("Office ID updated successfully");
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error updating office ID");
        }
    }
}
