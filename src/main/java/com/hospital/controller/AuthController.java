package com.hospital.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.dto.LoginRequest;
import com.hospital.dto.LoginResponse;
import com.hospital.entity.User;
import com.hospital.repository.UserRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost", "http://localhost:80", "http://localhost:3000"})
public class AuthController {
    
    @Autowired
    private UserRepository userRepository;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        System.out.println("Received login request: " + loginRequest);
        try {
            Optional<User> user = userRepository.findByUsernameAndPassword(
                loginRequest.getUsername(), 
                loginRequest.getPassword()
            );
            
            if (user.isPresent()) {
                return ResponseEntity.ok(new LoginResponse(
                    true, 
                    "Login successful", 
                    user.get().getUsername()
                ));
            } else {
                return ResponseEntity.ok(new LoginResponse(
                    false, 
                    "Invalid username or password"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.ok(new LoginResponse(
                false, 
                "Login failed: " + e.getMessage()
            ));
        }
    }
    
    @PostMapping("/signup")
    public ResponseEntity<LoginResponse> signup(@RequestBody LoginRequest signupRequest) {
        try {
            // Check if username already exists
            Optional<User> existingUser = userRepository.findByUsername(signupRequest.getUsername());
            if (existingUser.isPresent()) {
                return ResponseEntity.ok(new LoginResponse(
                    false, 
                    "Username already exists"
                ));
            }
            
            // Create new user
            User newUser = new User(signupRequest.getUsername(), signupRequest.getPassword());
            userRepository.save(newUser);
            
            return ResponseEntity.ok(new LoginResponse(
                true, 
                "Account created successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.ok(new LoginResponse(
                false, 
                "Signup failed: " + e.getMessage()
            ));
        }
    }
}
