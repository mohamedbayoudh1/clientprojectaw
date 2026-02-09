package com.example.banking.service;

import com.example.banking.entities.Event;
import com.example.banking.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;



@Service
public class EventService {

    @Autowired
    private EventRepository repository;

    // Get all events sorted by date and time
    public List<Event> getAllEventsSorted() {
        return repository.findAllByOrderByDateAscTimeAsc();
    }

    // Find an event by ID
    public Optional<Event> getEventById(Long id) {
        return repository.findById(id);
    }

    // Save or update an event
    public Event saveEvent(Event event) {
        return repository.save(event);
    }

    // Delete an event by ID
    public void deleteEvent(Long id) {
        repository.deleteById(id);
    }
}