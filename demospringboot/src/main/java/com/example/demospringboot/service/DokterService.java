package com.example.demospringboot.service;

import com.example.demospringboot.entity.Dokter;
import com.example.demospringboot.repository.DokterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DokterService {

    @Autowired
    private DokterRepository dokterRepository;

    public List<Dokter> getAllDokters() {
        return dokterRepository.findAll();
    }

    public Dokter getDokterById(int id) {
        return dokterRepository.findById(id).orElse(null);
    }

    public Dokter addDokter(Dokter dokter) {
        return dokterRepository.save(dokter);
    }

    public Dokter updateDokter(int id, Dokter dokter) {
        dokter.setId(id);
        return dokterRepository.save(dokter);
    }

    public void deleteDokter(int id) {
        dokterRepository.deleteById(id);
    }
}
