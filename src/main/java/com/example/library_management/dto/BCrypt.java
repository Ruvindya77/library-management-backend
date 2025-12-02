package com.example.library_management.dto;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class BCrypt {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String rawPassword = "Testing1011"; // The password you used during signup
        String hashedPassword = "$2a$10$lQ40OySPbh/S/Rnj0BrP9eO.kQwnCBZBx1Zn3Zcgp088s2yl61Gou"; // Copy from DB

        boolean matches = encoder.matches(rawPassword, hashedPassword);
        System.out.println("Password matches: " + matches);
    }
}
