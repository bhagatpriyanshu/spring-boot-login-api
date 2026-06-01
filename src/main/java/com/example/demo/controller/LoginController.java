package com.example.demo.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@RestController
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody User request) {

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElse(null);

        if (user != null &&
            user.getPassword().equals(request.getPassword())) {

            String token = UUID.randomUUID().toString();

            user.setToken(token);
            userRepository.save(user);

            return "Login Success Token : " + token;
        }

        return "Invalid User";
    }
}