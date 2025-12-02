
package com.example.library_management.controller;

import com.example.library_management.dto.LoginRequest;
import com.example.library_management.dto.SignupRequest;
import com.example.library_management.entity.User;
import com.example.library_management.security.JwtUtil;
import com.example.library_management.service.EmailService;
import com.example.library_management.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000") // ✅ Enable CORS for Next.js
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final EmailService emailService;

    public UserController(UserService userService, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, EmailService emailService) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.emailService = emailService;
    }

    // ✅ LIBRARIAN-only access
    @PreAuthorize("hasRole('LIBRARIAN')")
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PreAuthorize("hasRole('LIBRARIAN')")
    @PutMapping("/{id}/blacklist")
    public ResponseEntity<String> blacklistUser(@PathVariable Long id) {
        userService.blacklistUser(id);
        return ResponseEntity.ok("User blacklisted successfully");
    }

    // ✅ Signup Endpoint using DTO
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequest request) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        User savedUser = userService.createUser(user);

        // ✅ Send welcome email
        emailService.sendEmail(
                savedUser.getEmail(),
                "Welcome to Library Management System",
                "Hello " + savedUser.getEmail() + ", your account has been created successfully!"
        );

        return ResponseEntity.ok("User registered successfully");
    }

    // ✅ Login Endpoint with JWT
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        User user = userService.findByEmail(loginRequest.getEmail());
        if (user != null && passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
            return ResponseEntity.ok(Map.of(
                    "token", token,
                    "role", user.getRole().name()
            ));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }
}
