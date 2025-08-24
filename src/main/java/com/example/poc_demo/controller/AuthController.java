package com.example.poc_demo.controller;

import com.example.poc_demo.dto.AuthResponse;
import com.example.poc_demo.dto.LoginRequest;
import com.example.poc_demo.dto.UserRequest;
import com.example.poc_demo.model.User;
import com.example.poc_demo.service.JwtService;
import com.example.poc_demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/adduser")
    public ResponseEntity<AuthResponse> registerUser(@Valid @RequestBody UserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName());
        user.setUid(userRequest.getUid());
        user.setPassword(userRequest.getPassword());
        user.setRole(userRequest.getRole());

        User savedUser = userService.createUser(user);

        String token = jwtService.generateToken(userService.loadUserByUsername(savedUser.getUid()));

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUid(savedUser.getUid());
        response.setName(savedUser.getName());
        response.setRole(savedUser.getRole());
        response.setMessage("User registered successfully");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        if (userService.validateUserCredentials(loginRequest.getUid(), loginRequest.getPassword())) {
            UserDetails userDetails = userService.loadUserByUsername(loginRequest.getUid());
            String token = jwtService.generateToken(userDetails);

            // Since User implements UserDetails, we can safely cast
            User user = (User) userDetails;

            AuthResponse response = new AuthResponse();
            response.setToken(token);
            response.setUid(user.getUid());
            response.setName(user.getName());
            response.setRole(user.getRole());
            response.setMessage("Login successful");

            return ResponseEntity.ok(response);
        }

        throw new RuntimeException("Invalid credentials");
    }

    @GetMapping("/authtest")
    public String authTest() {
        return "authTest";
    }
}