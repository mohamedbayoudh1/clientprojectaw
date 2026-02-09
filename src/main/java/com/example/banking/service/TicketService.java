package com.example.banking.service;

import com.example.banking.DTO.TicketDTO;
import com.example.banking.entities.LocalClient;
import com.example.banking.entities.Ticket;

import com.example.banking.repository.LocalClientRepository;
import com.example.banking.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private LocalClientRepository localClientRepository;
    public List<TicketDTO> getTicketsByClientId(Long clientId) {
        List<Ticket> tickets = ticketRepository.findByClientId(clientId);
        return tickets.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
    // Convert Ticket entity to TicketDTO


    // Get all tickets as DTOs
    public List<TicketDTO> getAllTickets() {
        List<Ticket> tickets = ticketRepository.findAll();
        return tickets.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get a ticket by ID as a DTO
    public Optional<TicketDTO> getTicketById(Long id) {
        Optional<Ticket> ticket = ticketRepository.findById(id);
        return ticket.map(this::convertToDTO);
    }

    public TicketDTO createTicket(Long clientId, TicketDTO ticketDTO) {
        // Find the client by ID
        LocalClient client = localClientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        // Convert DTO to entity
        Ticket ticket = new Ticket();
        ticket.setSubject(ticketDTO.getSubject());
        ticket.setDescription(ticketDTO.getDescription());
        ticket.setPriority(ticketDTO.getPriority());
        ticket.setStatus(ticketDTO.getStatus());
        ticket.setEmail(ticketDTO.getEmail());
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setResponse(ticketDTO.getResponse());
        ticket.setClient(client); // Associate the ticket with the client

        // Save the ticket
        Ticket savedTicket = ticketRepository.save(ticket);

        // Convert the saved ticket back to DTO and return it
        return convertToDTO(savedTicket);
    }

    // Convert Ticket entity to TicketDTO
    private TicketDTO convertToDTO(Ticket ticket) {
        TicketDTO ticketDTO = new TicketDTO();
        ticketDTO.setId(ticket.getId());
        ticketDTO.setSubject(ticket.getSubject());
        ticketDTO.setDescription(ticket.getDescription());
        ticketDTO.setPriority(ticket.getPriority());
        ticketDTO.setStatus(ticket.getStatus());
        ticketDTO.setEmail(ticket.getEmail());
        ticketDTO.setCreatedAt(ticket.getCreatedAt());
        ticketDTO.setResponse(ticket.getResponse());
        return ticketDTO;
    }



    // Update a ticket by ID
    public TicketDTO updateTicket(Long id, Ticket ticketDetails) {
        Ticket ticket = ticketRepository.findById(id).orElseThrow();
        ticket.setResponse(ticketDetails.getResponse());
        ticket.setStatus(ticketDetails.getStatus());
        Ticket updatedTicket = ticketRepository.save(ticket);
        return convertToDTO(updatedTicket);
    }

    // Delete a ticket by ID
    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}
