package com.example.banking.controllers;

import com.example.banking.DTO.TicketDTO;
import com.example.banking.entities.Ticket;
import com.example.banking.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;
    @GetMapping("/client/{clientId}")
    public List<TicketDTO> getTicketsByClientId(@PathVariable Long clientId) {
        return ticketService.getTicketsByClientId(clientId);
    }
    @GetMapping
    public List<TicketDTO> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @GetMapping("/{id}")
    public TicketDTO getTicketById(@PathVariable Long id) {
        return ticketService.getTicketById(id).orElseThrow();
    }
    @PostMapping("/client/{clientId}")
    public ResponseEntity<TicketDTO> createTicket(@PathVariable Long clientId, @RequestBody TicketDTO ticketDTO) {
        TicketDTO createdTicket = ticketService.createTicket(clientId, ticketDTO);
        return ResponseEntity.ok(createdTicket);
    }

    @PutMapping("/{id}")
    public TicketDTO updateTicket(@PathVariable Long id, @RequestBody Ticket ticketDetails) {
        return ticketService.updateTicket(id, ticketDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteTicket(@PathVariable Long id) {
        ticketService.deleteTicket(id);
    }
}
