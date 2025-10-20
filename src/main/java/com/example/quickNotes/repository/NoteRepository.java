package com.example.quickNotes.repository;

import com.example.quickNotes.model.Note;
import com.example.quickNotes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {
    public List<Note> findByUser(User user);
    public Optional<Note> findById(Long id);
}
