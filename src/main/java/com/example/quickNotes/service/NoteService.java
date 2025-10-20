package com.example.quickNotes.service;

import com.example.quickNotes.model.Note;
import com.example.quickNotes.model.User;
import com.example.quickNotes.repository.NoteRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Getter
@Setter
@AllArgsConstructor
public class NoteService {

    private final NoteRepository noteRepository;

    public Note saveNote(Note note) {
        return noteRepository.save(note);
    }

    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    public Note findById(Long id) {
        Optional<Note> noteToFind = noteRepository.findById(id);
        if(noteToFind.isPresent()) {
            return noteToFind.get();
        } else {
            return null;
        }
    }

    public List<Note> findByUser(User user) {
        return noteRepository.findByUser(user);
    }

    public void delete(Note n) {
        noteRepository.delete(n);
    }
}
