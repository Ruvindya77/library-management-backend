package com.example.library_management.dto;
import com.example.library_management.entity.User;

public class SignupRequest {
    private String email;
    private String password;
    private User.Role role;  // Enum

    // Constructors, getters, setters
    public SignupRequest() {}
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public User.Role getRole() { return role; }
    public void setRole(User.Role role) { this.role = role; }
}
