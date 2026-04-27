package com.workshop.backend.controller;

import com.workshop.backend.model.User;
import com.workshop.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // ================= SIGNUP =================
    @PostMapping("/signup")
    public Map<String, Object> signup(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();

        String name = request.get("name");
        String email = request.get("email");
        String password = request.get("password");
        String role = request.get("role");
        String adminCode = request.get("adminCode"); // 🔥 NEW

        // Check if email already exists
        if (userRepository.findByEmail(email).isPresent()) {
            response.put("success", false);
            response.put("message", "Email already exists");
            return response;
        }

        // Create user object
        User user = new User();
        user.setName(name);
        user.setEmail(email);

        // Encrypt password
        user.setPassword(encoder.encode(password));

        // 🔐 ADMIN CODE CHECK (SAFE LOGIC)
        if ("admin".equalsIgnoreCase(role)) {
            if (adminCode == null || !adminCode.equals("ADMIN@2026")) {
                response.put("success", false);
                response.put("message", "Invalid Admin Code ❌");
                return response;
            }
            user.setRole("admin");
        } else {
            user.setRole("user");
        }

        // Save user
        userRepository.save(user);

        response.put("success", true);
        response.put("message", "User Registered Successfully");

        return response;
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody User loginData) {
        Map<String, Object> response = new HashMap<>();

        Optional<User> userOpt = userRepository.findByEmail(loginData.getEmail());

        // User not found
        if (userOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "User not found");
            return response;
        }

        User user = userOpt.get();

        // Password check
        if (!encoder.matches(loginData.getPassword(), user.getPassword())) {
            response.put("success", false);
            response.put("message", "Invalid password");
            return response;
        }

        // Prepare user data
        Map<String, Object> userData = new HashMap<>();
        userData.put("id", user.getId());
        userData.put("name", user.getName());
        userData.put("email", user.getEmail());
        userData.put("role", user.getRole());

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("user", userData);

        return response;
    }
}