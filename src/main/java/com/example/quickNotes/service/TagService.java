package com.example.quickNotes.service;

import com.example.quickNotes.model.Note;
import com.example.quickNotes.model.Tag;
import com.example.quickNotes.repository.TagRepository;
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
public class TagService {

    private final TagRepository tagRepository;

    public List<Tag> findAll() {
        return tagRepository.findAll();
    }

    public Tag saveTag(Tag t) {
        return tagRepository.save(t);
    }

    public void deleteTag(Tag t) {
        tagRepository.delete(t);
    }

    public Tag findById(Long id) {
        Optional<Tag> tagToFind = tagRepository.findById(id);
        if(tagToFind.isPresent()) {
            return tagToFind.get();
        } else {
            return null;
        }
    }
}
