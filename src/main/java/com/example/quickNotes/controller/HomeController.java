package com.example.quickNotes.controller;

import com.example.quickNotes.model.Note;
import com.example.quickNotes.model.User;
import com.example.quickNotes.service.NoteService;
import com.example.quickNotes.service.UserService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
@Getter
@Setter
@AllArgsConstructor
public class HomeController {

    private final UserService userService;
    private final NoteService noteService;

    @GetMapping("/home")
    public String home(Model model) {
        User userLoggedIn = userService.findByIsLogged(1);
        List<Note> allNotes = noteService.findByUser(userLoggedIn);
        String errorText = "";
        if(allNotes.isEmpty()) {
            errorText = "No notes.";
        }
        List<User> allUsers = userService.findAll();
        model.addAttribute("errorText", errorText);
        model.addAttribute("userLoggedIn", userLoggedIn);
        model.addAttribute("allNotes", allNotes);
        model.addAttribute("allUsers", allUsers);
        return "home";
    }

    @PostMapping("/logout")
    public String logout(Model model) {
        List<User> allUsers = userService.findAll();
        for(User u : allUsers) {
            u.setIsLogged(0);
        }
        return "redirect:/";
    }

    @PostMapping("/deleteUser/{userId}")
    public String deleteUser(@PathVariable("userId") Long id,
                             Model model) {
        User userToDelete = userService.findByIsLogged(1);
        List<Note> notesToDelete = noteService.findByUser(userToDelete);

        for(Note n : notesToDelete) {
            noteService.delete(n);
        }

        userService.deleteUser(userToDelete);

        return "redirect:/login";
    }
}
