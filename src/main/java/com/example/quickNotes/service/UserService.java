package com.example.quickNotes.service;

import com.example.quickNotes.model.User;
import com.example.quickNotes.repository.UserRepository;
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
public class UserService {

    private final UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User findByIsLogged(int isLogged) {
        Optional<User> userToFind = userRepository.findByIsLogged(1);
        if(userToFind.isPresent()) {
            return userToFind.get();
        } else {
            return null;
        }
    }

    public void deleteUser(User u) {
        userRepository.delete(u);
    }

    public User findByUsernameAndPassword(String username, String password) {
        Optional<User> userToFind = userRepository.findByUsernameAndPassword(username, password);
        if(userToFind.isPresent()) {
            return userToFind.get();
        } else {
            return null;
        }
    }
}
