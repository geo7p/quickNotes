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
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Controller
@Getter
@Setter
@AllArgsConstructor
public class NoteController {

    private final UserService userService;
    private final NoteService noteService;

    @PostMapping("/createNotePost")
    public String createNotePost(Model model) {
        return "redirect:/createNote";
    }

    @GetMapping("/createNote")
    public String createNote(Model model) {
        Note noteToCreate = new Note();
        String errorText = "";
        model.addAttribute("noteToCreate", noteToCreate);
        model.addAttribute("errorText", errorText);
        return "create-note";
    }

    @PostMapping("/addNote")
    public String addNote(@RequestParam("noteTitle") String title,
                          @RequestParam("noteSubtitle") String subtitle,
                          @RequestParam("noteContent") String content,
                          Model model) {
        String errorText = "";
        int ok = 1;
        if(title.equals("")) {
            errorText += "Title is missing. ";
            ok = 0;
        }
        if(subtitle.equals("")) {
            errorText += "Subtitle is missing. ";
            ok = 0;
        }
        if(content.equals("")) {
            errorText += "Content is missing. ";
            ok = 0;
        }
        if(ok == 0) {
            model.addAttribute("errorText", errorText);
            model.addAttribute("noteToCreate", new Note(title, subtitle, content));
            return "create-note";
        }
        else {
            User userLoggedIn = userService.findByIsLogged(1);
            Note noteToAdd = new Note(title, subtitle, content, userLoggedIn);
            noteService.saveNote(noteToAdd);
            List<Note> allNotesByUserLoggedIn = noteService.findByUser(userLoggedIn);
            userLoggedIn.setNotes(allNotesByUserLoggedIn);
            userService.saveUser(userLoggedIn);
            List<User> allUsers = userService.findAll();
            errorText = "";
            model.addAttribute("allNotes", allNotesByUserLoggedIn);
            model.addAttribute("allUsers", allUsers);
            model.addAttribute("userLoggedIn", userLoggedIn);
            model.addAttribute("errorText", errorText);
            return "redirect:/home";
        }
    }

    @PostMapping("/deleteNote/{id}")
    public String deleteNote(@PathVariable("id") Long id,
                             Model model) {
        Note noteToDelete = noteService.findById(id);
        noteService.delete(noteToDelete);
        User userLoggedIn = userService.findByIsLogged(1);
        List<Note> allNotes = noteService.findByUser(userLoggedIn);
        userLoggedIn.setNotes(allNotes);
        userService.saveUser(userLoggedIn);
        List<User> allUsers = userService.findAll();

        String errorText = "";

        if(allNotes.isEmpty()) {
            errorText = "No notes";
        }

        model.addAttribute("errorText", errorText);
        model.addAttribute("allNotes", allNotes);
        model.addAttribute("allUsers", allUsers);
        model.addAttribute("userLoggedIn", userLoggedIn);

        return "home";
    }

    @PostMapping("/filter")
    public String filter(@RequestParam("filterTitle") String filterTitle,
                         @RequestParam("filterSubtitle") String filterSubtitle,
                         @RequestParam("filterContent") String filterContent,
                         Model model) {
        User userLoggedIn = userService.findByIsLogged(1);
        List<Note> allNotes = noteService.findByUser(userLoggedIn);
        String errorText = "";

        if(!allNotes.isEmpty()) {
            if(filterTitle.isEmpty() && filterContent.isEmpty() && filterSubtitle.isEmpty()) {
                model.addAttribute("allNotes", allNotes);
            } else {
                List<Note> filteredNotes = allNotes.stream()
                        .filter(note -> filterTitle.isEmpty() || note.getTitle().equals(filterTitle))
                        .filter(note -> filterSubtitle.isEmpty() || note.getSubtitle().equals(filterSubtitle))
                        .filter(note -> filterContent.isEmpty() || note.getContent().equals(filterContent))
                        .toList();
                if(filteredNotes.isEmpty()) {
                    if(allNotes.isEmpty()) {
                        errorText = "No notes to find!!!!!!";
                    } else {
                        errorText = "No filtered notes";
                    }
                }
                model.addAttribute("allNotes", filteredNotes);
            }
        } else {
            model.addAttribute("allNotes", allNotes);
            errorText = "No notes to find!!!";
        }

        List<User> allUsers = userService.findAll();

        model.addAttribute("userLoggedIn", userLoggedIn);
        model.addAttribute("allUsers", allUsers);
        model.addAttribute("errorText", errorText);
        return "home";
    }

    @GetMapping("/updateNote/{id}")
    public String updateNote(@PathVariable("id") Long id,
                             Model model) {
        Note noteToUpdate = noteService.findById(id);
        model.addAttribute("noteToUpdate", noteToUpdate);
        return "update-note";
    }

    @PostMapping("/updateNotePost/{id}")
    public String updateNotePost(@PathVariable("id") Long id,
                                 @RequestParam("title") String title,
                                 @RequestParam("subtitle") String subtitle,
                                 @RequestParam("content") String content,
                                 Model model) {
        User userLoggedIn = userService.findByIsLogged(1);

        Note newNote = noteService.findById(id);
        newNote.setTitle(title);
        newNote.setSubtitle(subtitle);
        newNote.setContent(content);
        noteService.saveNote(newNote);

        List<Note> allNotes = noteService.findByUser(userLoggedIn);

        String errorText = "";

        List<User> allUsers = userService.findAll();

        model.addAttribute("allNotes", allNotes);
        model.addAttribute("allUsers", allUsers);
        model.addAttribute("userLoggedIn", userLoggedIn);
        model.addAttribute("errorText", errorText);

        return "home";
    }
}
