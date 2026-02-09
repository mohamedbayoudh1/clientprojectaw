package com.example.banking.service;

import com.example.banking.entities.Note;
import com.example.banking.entities.User;
import com.example.banking.repository.NoteRepository;
import com.example.banking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteService(NoteRepository noteRepository, UserRepository userRepository) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public List<Note> getNotesByUserId(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User with ID " + userId + " not found."));
        return noteRepository.findByUser(user);
    }

    public Note createNote(Note note) {
        Long userId = note.getUserId();
        if (userId == null) {
            throw new IllegalArgumentException("User ID must not be null.");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User with ID " + userId + " not found."));

        note.setUser(user);
        note.setDate(LocalDateTime.now());
        return noteRepository.save(note);
    }

    public Note updateNote(Long id, Note updatedNote) {
        return noteRepository.findById(id)
                .map(existingNote -> {
                    existingNote.setTitle(updatedNote.getTitle());
                    existingNote.setContent(updatedNote.getContent());
                    existingNote.setDate(LocalDateTime.now());
                    return noteRepository.save(existingNote);
                })
                .orElseThrow(() -> new IllegalArgumentException("Note with ID " + id + " not found."));
    }

    public void deleteNote(Long id) {
        if (!noteRepository.existsById(id)) {
            throw new IllegalArgumentException("Note with ID " + id + " not found.");
        }
        noteRepository.deleteById(id);
    }
}
