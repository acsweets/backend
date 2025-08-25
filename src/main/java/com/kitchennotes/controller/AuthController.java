package com.kitchennotes.controller;

import com.kitchennotes.dto.ErrorResponse;
import com.kitchennotes.dto.JwtResponse;
import com.kitchennotes.dto.LoginRequest;
import com.kitchennotes.dto.RegisterRequest;
import com.kitchennotes.service.CategoryService;
import com.kitchennotes.model.User;
import com.kitchennotes.repository.UserRepository;
import com.kitchennotes.security.UserDetailsImpl;
import com.kitchennotes.util.JwtUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    CategoryService categoryService;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        System.out.println("=== LOGIN DEBUG START ===");
        System.out.println("Username: " + loginRequest.getUsername());
        System.out.println("Password: " + loginRequest.getPassword());
        
        try {
            // 1. 查找用户
            System.out.println("Step 1: Finding user...");
            User user = userRepository.findByUsername(loginRequest.getUsername())
                    .orElse(null);
            
            if (user == null) {
                System.out.println("ERROR: User not found in database");
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("User not found"));
            }
            
            System.out.println("User found - ID: " + user.getId() + ", Username: " + user.getUsername());
            System.out.println("Stored password hash: " + user.getPassword());
            
            // 2. 验证密码
            System.out.println("Step 2: Checking password...");
            boolean passwordMatches = encoder.matches(loginRequest.getPassword(), user.getPassword());
            System.out.println("Password matches: " + passwordMatches);
            
            if (!passwordMatches) {
                System.out.println("ERROR: Password does not match");
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid password"));
            }
            
            // 3. 创建JWT
            System.out.println("Step 3: Creating JWT token...");
            UserDetailsImpl userDetails = UserDetailsImpl.build(user);
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                    userDetails, null, userDetails.getAuthorities());
            
            String jwt = jwtUtils.generateJwtToken(authentication);
            System.out.println("JWT created successfully");
            
            System.out.println("=== LOGIN SUCCESS ===");
            return ResponseEntity.ok(new JwtResponse(jwt,
                    user.getId(),
                    user.getUsername(),
                    user.getEmail()));
                    
        } catch (Exception e) {
            System.out.println("=== LOGIN ERROR ===");
            System.out.println("Exception: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
            e.printStackTrace();
            
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Login failed: " + e.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Username is already taken!"));
        }

        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Email is already in use!"));
        }

        // Create new user's account
        User user = new User(signUpRequest.getUsername(),
                signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()));

        User savedUser = userRepository.save(user);
        
        // 为新用户创建默认类别
        categoryService.createDefaultCategoriesForUser(savedUser);

        return ResponseEntity.ok("{\"message\": \"User registered successfully!\"}");
    }
}