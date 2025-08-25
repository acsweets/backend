package com.kitchennotes.controller;

import com.kitchennotes.model.User;
import com.kitchennotes.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/password-check/{username}/{password}")
    public String testPassword(@PathVariable String username, @PathVariable String password) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            return "User not found: " + username;
        }
        
        boolean matches = passwordEncoder.matches(password, user.getPassword());
        return "Username: " + username + 
               ", Password matches: " + matches + 
               ", Stored hash: " + user.getPassword().substring(0, 20) + "...";
    }
}