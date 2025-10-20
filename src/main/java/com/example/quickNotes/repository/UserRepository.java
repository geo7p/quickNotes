package com.example.quickNotes.repository;

import com.example.quickNotes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    public Optional<User> findById(Long id);
    public Optional<User> findByIsLogged(int isLogged);
    public Optional<User> findByUsernameAndPassword(String username, String password);
}
