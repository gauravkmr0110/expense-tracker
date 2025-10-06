package com.gaurav.expensetracker.controller;

import com.gaurav.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class RegisterController {
    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegister() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegister(@RequestParam("username") String username,
                                 @RequestParam("email") String email,
                                 @RequestParam("password") String password,
                                 Model model) {
        username = username.trim();
        password = password.trim();

        if (userService.existsByUsernameOrEmail(username, email)) {
            model.addAttribute("error", "User with this username or email already exists");
            return "register";
        }

        userService.createUser(username, email, password);
        return "redirect:/login";
    }
}
