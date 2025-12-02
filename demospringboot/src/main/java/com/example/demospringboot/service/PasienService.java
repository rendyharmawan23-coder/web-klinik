package com.example.demospringboot.service;

import com.example.demospringboot.entity.Pasien;
import com.example.demospringboot.repository.PasienRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PasienService {

    @Autowired
    private PasienRepository pasienRepository;

    public List<Pasien> getAllPasiens() {
        return pasienRepository.findAll();
    }

    public Pasien getPasienById(int id) {
        return pasienRepository.findById(id).orElse(null);
    }

    public Pasien addPasien(Pasien pasien) {
        return pasienRepository.save(pasien);
    }

    public Pasien updatePasien(int id, Pasien pasien) {
        pasien.setId(id);
        return pasienRepository.save(pasien);
    }

    public void deletePasien(int id) {
        pasienRepository.deleteById(id);
    }

    public Optional<Pasien> findByEmail(String email) {
        return pasienRepository.findByEmail(email); // assuming this is defined in your repository
    }

    public boolean existsByEmail(String email) {
        return pasienRepository.findByEmail(email).isPresent();
    }
}
