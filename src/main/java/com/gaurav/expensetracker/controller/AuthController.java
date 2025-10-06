package com.gaurav.expensetracker.controller;

import com.gaurav.expensetracker.model.User;
import com.gaurav.expensetracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.gaurav.expensetracker.config.*;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.gaurav.expensetracker.config.AppConfig;

@Controller
public class AuthController {
    @Autowired
    private UserService userService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;


    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }


    @PostMapping("/login")
    public String handleLogin(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              Model model) {
        username = username.trim();
        password = password.trim();

        User user = userService.findByUsername(username);
        System.out.println("User found: " + (user != null));
        if(user != null) {
            System.out.println("DB password: " + user.getPassword());
            System.out.println("Raw password: " + password);
            System.out.println("Matches: " + passwordEncoder.matches(password, user.getPassword()));
        }


        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return "redirect:/expenses/dashboard";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }


}
