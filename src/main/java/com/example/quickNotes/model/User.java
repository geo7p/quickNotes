package com.example.quickNotes.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "USERS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue
    private Long id;

    private String username;
    private String password;

    private int isLogged;

    @OneToMany(mappedBy = "user")
    private List<Note> notes = new ArrayList<>();

    public User(String username, String password, int isLogged, List<Note> notes) {
        this.username = username;
        this.password = password;
        this.isLogged = isLogged;
        this.notes = notes;
    }
}
