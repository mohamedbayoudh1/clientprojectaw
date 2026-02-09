package com.example.banking.controllers;

import com.example.banking.entities.Contact;
import com.example.banking.repository.ContactRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @Operation(summary = "Add a new contact", description = "Add a new contact to the contact list.")
    @PostMapping
    public Contact addContact(@RequestBody Contact contact) {
        return contactRepository.save(contact);
    }

    @Operation(summary = "Get all contacts", description = "Retrieve all contacts in the system.")
    @GetMapping
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    @Operation(summary = "Get contact by ID", description = "Retrieve a specific contact by its ID.")
    @GetMapping("/{id}")
    public Contact getContactById(@PathVariable Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found with ID: " + id));
    }

    @Operation(summary = "Update an existing contact", description = "Update the details of an existing contact.")
    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact updatedContact) {
        return contactRepository.findById(id)
                .map(contact -> {
                    contact.setEnterpriseName(updatedContact.getEnterpriseName());
                    contact.setEmail1(updatedContact.getEmail1());
                    contact.setEmail2(updatedContact.getEmail2());
                    contact.setMobile1(updatedContact.getMobile1());
                    contact.setMobile2(updatedContact.getMobile2());
                    return contactRepository.save(contact);
                })
                .orElseThrow(() -> new RuntimeException("Contact not found with ID: " + id));
    }

    @Operation(summary = "Delete a contact", description = "Delete a specific contact by its ID.")
    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable Long id) {
        contactRepository.deleteById(id);
        return "Contact deleted successfully!";
    }
}
