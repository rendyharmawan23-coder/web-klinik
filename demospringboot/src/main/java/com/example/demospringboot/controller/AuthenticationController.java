package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.entity.PasienDetails;
import com.example.demospringboot.entity.Admin;  // Assuming Admin is a different entity
import com.example.demospringboot.entity.AdminDetails;
import com.example.demospringboot.service.PasienService;
import com.example.demospringboot.service.AdminService;  // Assuming AdminService exists
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.demospringboot.service.CustomUserDetailsService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AuthenticationManager;


@Controller
public class AuthenticationController {

    private static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);

    @Autowired
    private PasienService pasienService;
    
    @Autowired
    private AdminService adminService;  // Service to manage admin login

    @Autowired
    private AuthenticationManager authenticationManager;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // Display login form
    @GetMapping("/login")
    public String showLoginForm() {
        return "auth/login";  // Login page
    }

    @PostMapping("/proses-login")
    public String login(@RequestParam("username") String username, @RequestParam("password") String password, Model model) {
        // Log the username and password (don't log the password in production for security reasons)
        logger.debug("Login attempt for username: {}", username);

        // Authenticate using Spring Security's AuthenticationManager
        try {
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
            );

            // Set the authenticated user in the SecurityContext
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // After successful authentication, check the role of the user
            Object principal = authentication.getPrincipal();

            if (principal instanceof Pasien) {
                Pasien pasien = (Pasien) principal;
                logger.debug("Pasien authenticated: {}", pasien.getEmail());

                // You can check or load additional data related to Pasien if necessary
                // Example: Load their registration details or other info

                // Redirect to Pasien dashboard
                return "redirect:/pasien/dashboard";
            } else if (principal instanceof Admin) {
                Admin admin = (Admin) principal;
                logger.debug("Admin authenticated: {}", admin.getUsername());

                // Admin-specific logic here, like additional checks or loading admin-specific data

                // Redirect to Admin dashboard
                return "redirect:/admin/dashboard";
            } else {
                // Unknown user type, possibly handle an error here
                logger.debug("Unknown user type authenticated: {}", username);
            }

        } catch (BadCredentialsException e) {
            // Handle failed authentication (wrong credentials)
            logger.debug("Authentication failed for username: {}", username);
            model.addAttribute("error", "Email atau password salah.");
        }

        // If authentication fails, return to the login page
        return "auth/login";
    }
    // Display registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("pasien", new Pasien());  // Add an empty Pasien object to the model
        return "auth/register";  // Registration page
    }

    // Handle registration form submission
    @PostMapping("/register")
    public String register(@ModelAttribute("pasien") Pasien pasien, Model model) {
        // Check if email already exists
        if (pasienService.existsByEmail(pasien.getEmail())) {
            model.addAttribute("error", "Email sudah digunakan. Gunakan email lain.");
            return "auth/register";  // Return to register page if email is already in use
        }

        // Encrypt the password before saving
        String encodedPassword = passwordEncoder.encode(pasien.getPassword());
        pasien.setPassword(encodedPassword);

        // Save the Pasien entity
        pasienService.addPasien(pasien);

        // Add success message and redirect to login page
        model.addAttribute("message", "Registrasi berhasil! Silakan login.");
        return "auth/login";  // Redirect to login page after successful registration
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Get the currently authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
        // Check if the authenticated user is an instance of PasienDetails or AdminDetails
            if (authentication.getPrincipal() instanceof PasienDetails) {
                // If the user is a Pasien, redirect to /pasien/dashboard
                return "pasien/dashboard";
            } else if (authentication.getPrincipal() instanceof AdminDetails) {
                // If the user is an Admin, redirect to /admin/dashboard
                return "admin/dashboard";
            }
        }

        // If the user is not authenticated, redirect to login page
        return "redirect:/login";
    }
}
