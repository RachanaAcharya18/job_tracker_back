package com.example.jobbackend.controller;

import com.example.jobbackend.model.User;
import com.example.jobbackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = {
    "http://localhost:8081",
    "http://localhost:8080",
    "http://10.150.193.180:8081"
})public class UserController {

    @Autowired
    private UserRepository repo;

    // ✅ REGISTER
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        // Check if username already exists
        if (repo.existsByUsername(user.getUsername())) {
            return "Username already exists";
        }

        repo.save(user);
        return "User registered successfully";
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> existing = repo.findByUsername(user.getUsername());

        if (existing.isPresent()) {

            User dbUser = existing.get();

            if (dbUser.getPassword().equals(user.getPassword())) {
                return "Login Successful";
            }
        }

        return "Invalid credentials";
    }
}