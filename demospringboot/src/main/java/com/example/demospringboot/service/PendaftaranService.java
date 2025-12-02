package com.example.demospringboot.service;

import com.example.demospringboot.entity.Pendaftaran;
import com.example.demospringboot.repository.PendaftaranRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PendaftaranService {

    @Autowired
    private PendaftaranRepository pendaftaranRepository;

    public Optional<Pendaftaran> findById(int id) {
        return pendaftaranRepository.findById(id);
    }

  
    public List<Pendaftaran> getAllPendaftaran() {
        return pendaftaranRepository.findAll();
    }

    public Pendaftaran getPendaftaranById(int id) {
        return pendaftaranRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Pendaftaran dengan ID " + id + " tidak ditemukan")
                );
    }

    public Pendaftaran savePendaftaran(Pendaftaran pendaftaran) {
        return pendaftaranRepository.save(pendaftaran);
    }

    public void deletePendaftaran(int id) {
        pendaftaranRepository.deleteById(id);
    }

    public List<Pendaftaran> getPendaftaranByPasien(int pasienId) {
        return pendaftaranRepository.findByPasienId(pasienId);
    }
}
