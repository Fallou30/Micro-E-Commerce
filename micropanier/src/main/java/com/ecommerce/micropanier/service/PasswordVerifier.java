package com.ecommerce.micropanier.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordVerifier {
    public static void main(String[] args) {
        String plainPassword = "admin"; // Mot de passe en clair
        String hashedPassword = "$2a$10$GWOL5lmY4bvlT/Za2ZAmUOty9kHMaqXw5DPhBCEXQywsGz/mMJv5q"; // Le hachage que vous avez

        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        boolean isPasswordMatch = passwordEncoder.matches(plainPassword, hashedPassword);

        if (isPasswordMatch) {
            System.out.println("Le mot de passe est valide.");
        } else {
            System.out.println("Le mot de passe est invalide.");
        }
    }
}
