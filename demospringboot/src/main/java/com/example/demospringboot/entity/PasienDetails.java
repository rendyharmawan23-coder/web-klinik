package com.example.demospringboot.entity;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;

public class PasienDetails implements UserDetails {

    private Pasien pasien; // Reference to your Pasien entity

    public PasienDetails(Pasien pasien) {
        this.pasien = pasien;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Return the authorities (roles) for Pasien
        return Arrays.asList(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return pasien.getPassword(); // Get the password from Pasien
    }

    @Override
    public String getUsername() {
        return pasien.getEmail(); // Get the username (email) from Pasien
    }

    @Override
    public boolean isAccountNonExpired() {
        return true; // Implement your logic if needed
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Implement your logic if needed
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Implement your logic if needed
    }

    @Override
    public boolean isEnabled() {
        return true; // Implement your logic if needed
    }

    // Getter for the Pasien object
    public Pasien getPasien() {
        return pasien;
    }
}
