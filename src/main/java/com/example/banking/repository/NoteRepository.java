package com.example.banking.repository;

import com.example.banking.entities.Note;
import com.example.banking.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    /**
     * Find all notes associated with a specific user.
     *
     * @param user the user whose notes need to be fetched
     * @return list of notes for the specified user
     */
    List<Note> findByUser(User user);
}