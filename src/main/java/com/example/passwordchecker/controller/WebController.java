package com.example.passwordchecker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.passwordchecker.service.PasswordService;

@Controller
public class WebController {

    @Autowired
    private PasswordService passwordService;

    @GetMapping("/")
    public String index() {
        System.out.println("=== Loading index page ===");
        return "index";
    }

    @PostMapping("/check")
    public String checkPassword(@RequestParam String username,
                                @RequestParam String password,
                                Model model) {
        
        System.out.println("=== FORM SUBMISSION START ===");
        System.out.println("Username: " + username);
        System.out.println("Password: " + (password != null ? "[" + password.length() + " chars]" : "null"));
        
        try {
            var result = passwordService.evaluate(password);
            System.out.println("Evaluation successful: " + result);
            
            model.addAttribute("username", username);
            model.addAttribute("label", result.get("label"));
            model.addAttribute("score", result.get("score"));
            model.addAttribute("hash", result.get("hash"));
            
            System.out.println("=== FORM SUBMISSION SUCCESS ===");
            return "result";
            
        } catch (Exception e) {
            System.out.println("=== FORM SUBMISSION ERROR ===");
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace(); // This will show the full stack trace
            
            model.addAttribute("error", "System error: " + e.getMessage());
            return "index";
        }
    }

    @GetMapping("/users")
    public String viewUsers(Model model) {
        System.out.println("=== Loading users page ===");
        model.addAttribute("message", "Database functionality coming soon!");
        return "users";
    }
}