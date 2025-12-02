package com.example.demospringboot.service;

import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.repository.PasienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collection;
import java.util.Optional;

import com.example.demospringboot.entity.PasienDetails;
import com.example.demospringboot.entity.AdminDetails;
import com.example.demospringboot.entity.Admin;
import com.example.demospringboot.repository.AdminRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final PasienRepository pasienRepository;
    private final AdminRepository adminRepository;

    @Autowired
    public CustomUserDetailsService(PasienRepository pasienRepository, AdminRepository adminRepository) {
        this.pasienRepository = pasienRepository;
        this.adminRepository = adminRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // First, check the Pasien table
        Optional<Pasien> optionalPasien = pasienRepository.findByEmail(username);
        if (optionalPasien.isPresent()) {
            Pasien pasien = optionalPasien.get();
            // Return PasienDetails which wraps the Pasien entity
            return new PasienDetails(pasien);
        }

        // If not found in Pasien, check the Admin table
        Optional<Admin> optionalAdmin = adminRepository.findByEmail(username);
        if (optionalAdmin.isPresent()) {
            Admin admin = optionalAdmin.get();
            // Return AdminDetails which wraps the Admin entity
            return new AdminDetails(admin);
        }

        // If not found in either table, throw an exception
        throw new UsernameNotFoundException("User not found with email: " + username);
    }
}
