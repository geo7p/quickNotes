package com.example.quickNotes.controller;

import com.example.quickNotes.model.User;
import com.example.quickNotes.service.NoteService;
import com.example.quickNotes.service.UserService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@Getter
@Setter
@AllArgsConstructor
public class LoginController {

    private final UserService userService;
    private final NoteService noteService;

    @GetMapping("/")
    public String home(Model model) {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login(Model model) {
        String errorText = "No error";
        model.addAttribute("errorText", errorText);
        User userToAdd = new User();
        model.addAttribute("userToAdd", userToAdd);
        List<User> allUsers = userService.findAll();
        model.addAttribute("allUsers", allUsers);
        return "login";
    }

    @PostMapping("/loginPost")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        Model model) {
        String errorText = "No error";
        List<User> allUsers = userService.findAll();
        int k = 0;
        if(username == "" || password == "") {
            k = -1;
        } else {
            for(User u : allUsers) {
                if(!u.getUsername().equals(username) && !u.getPassword().equals(password)) {
                    k = 1;
                }
            }
        }
        if (k == -1) {
            errorText = "One of the fields is missing.";
            model.addAttribute("errorText", errorText);
            model.addAttribute("allUsers", allUsers);
            model.addAttribute("errorText", errorText);
            return "login";
        }
        else if (k == 0) {
            errorText = "Username / Password not found";
            model.addAttribute("errorText", errorText);
            model.addAttribute("allUsers", allUsers);
            model.addAttribute("errorText", errorText);
            return "login";
        } else {
            for(User u : allUsers) {
                if(!u.getUsername().equals(username) && !u.getPassword().equals(password)) {
                    u.setIsLogged(0);
                    userService.saveUser(u);
                }
                User userLogged = userService.findByUsernameAndPassword(username, password);
                userLogged.setIsLogged(1);
                userService.saveUser(userLogged);

            }
            return "redirect:/home";
        }
    }

    @PostMapping("/changeToLogin")
    public String changeToLogin() {
        return "redirect:/login";
    }

    @GetMapping("/createUser")
    public String createUser(Model model) {
        String errorText = "No error!";
        User userToCheck = new User();
        List <User> allUsers = userService.findAll();
        model.addAttribute("errorText", errorText);
        model.addAttribute("userToCheck", userToCheck);
        model.addAttribute("allUsers", allUsers);
        return "create-user";
    }

    @PostMapping("/createUserPost")
    public String createUser(@RequestParam("username") String username,
                             @RequestParam("password") String password,
                             Model model) {
        int k = 0;
        String errorText = "No errors!";
        List<User> allUsers = userService.findAll();
        if(username == "" || password == "") {
            k = -1;
        } else {
            for(User u : allUsers) {
                if(u.getUsername().equals(username) || u.getPassword().equals(password)) {
                    k = 1;
                }
            }
        }
        if(k == -1) {
            errorText = "One of the fields is missing!";
            model.addAttribute("errorText", errorText);
            model.addAttribute("userToCheck", new User());
            model.addAttribute("allUsers", allUsers);
            return "create-user";
        } else if(k == 1) {
            errorText = "Username or password is identical!";
            model.addAttribute("errorText", errorText);
            model.addAttribute("userToCheck", new User());
            model.addAttribute("allUsers", allUsers);
            return "create-user";
        } else {
            for(User u : allUsers) {
                u.setIsLogged(0);
                userService.saveUser(u);
            }
            User u1 = new User(username, password, 1, new ArrayList<>());
            userService.saveUser(u1);
            return "redirect:/home";
        }
    }

    @PostMapping("/changeToCreateUser")
    public String changeToCreateUser() {
        return "redirect:/createUser";
    }
}
