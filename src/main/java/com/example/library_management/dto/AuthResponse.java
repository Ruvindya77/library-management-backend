package com.example.library_management.dto;

import com.example.library_management.entity.User;

public class AuthResponse {
    private Integer id;
    private String email;
    private User.Role role;
    private String token;  // Only for login

    public AuthResponse(Integer id, String email, User.Role role) {
        this.id = id;
        this.email = email;
        this.role = role;
    }

    public AuthResponse(String token, User.Role role) {
        this.token = token;
        this.role = role;
    }

    // Getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}