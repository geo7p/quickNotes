package com.example.quickNotes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "NOTES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Note {

    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private String subtitle;
    private String content;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany(mappedBy = "notes")
    private Set<Tag> tags = new HashSet<>();

    public Note(String title, String subtitle, String content, User user) {
        this.title = title;
        this.subtitle = subtitle;
        this.content = content;
        this.user = user;
    }

    public Note(String title, String subtitle, String content) {
        this.title = title;
        this.subtitle = subtitle;
        this.content = content;
    }
}
