package com.example.passwordchecker.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class PasswordService {

    public Map<String, Object> evaluate(String password) {
        System.out.println("=== PasswordService Called ===");
        
        try {
            // Try to use BCrypt if available
            return evaluateWithBCrypt(password);
        } catch (Exception e) {
            System.out.println("BCrypt failed, using simple evaluation: " + e.getMessage());
            // Fallback to simple evaluation
            return evaluateSimple(password);
        }
    }

    private Map<String, Object> evaluateWithBCrypt(String password) {
        System.out.println("Attempting BCrypt evaluation...");
        
        // Try to load BCrypt dynamically
        try {
            Class<?> bcryptClass = Class.forName("org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder");
            Object encoder = bcryptClass.getDeclaredConstructor().newInstance();
            var encodeMethod = bcryptClass.getMethod("encode", CharSequence.class);
            
            int score = calculateScore(password);
            String label = getStrengthLabel(score);
            String hash = (String) encodeMethod.invoke(encoder, password);
            
            System.out.println("BCrypt successful! Hash: " + hash);
            
            Map<String, Object> result = new HashMap<>();
            result.put("score", score);
            result.put("label", label);
            result.put("hash", hash);
            return result;
            
        } catch (Exception e) {
            System.out.println("BCrypt initialization failed: " + e.getMessage());
            throw new RuntimeException("BCrypt not available");
        }
    }

    private Map<String, Object> evaluateSimple(String password) {
        System.out.println("Using simple evaluation...");
        
        int score = calculateScore(password);
        String label = getStrengthLabel(score);
        
        Map<String, Object> result = new HashMap<>();
        result.put("score", score);
        result.put("label", label);
        result.put("hash", "BCrypt not available - using simulated hash");
        return result;
    }

    private int calculateScore(String password) {
        if (password == null || password.trim().isEmpty()) return 0;
        
        int score = 0;
        int len = password.length();

        if (len >= 12) score += 3;
        else if (len >= 8) score += 2;
        else if (len >= 6) score += 1;

        if (password.matches(".*\\d.*")) score += 1;
        if (password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) score += 1;
        if (password.matches(".*[A-Z].*") && password.matches(".*[a-z].*")) score += 1;

        return score;
    }
    
    private String getStrengthLabel(int score) {
        if (score <= 1) return "Very Weak";
        else if (score == 2) return "Weak";
        else if (score <= 4) return "Moderate";
        else if (score == 5) return "Strong";
        else return "Very Strong";
    }
}