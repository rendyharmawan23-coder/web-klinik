package com.example.demospringboot.service;

import com.example.demospringboot.entity.Obat;
import com.example.demospringboot.repository.ObatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObatService {

    @Autowired
    private ObatRepository obatRepository;

    public List<Obat> getAllObats() {
        return obatRepository.findAll();
    }

    public Obat getObatById(int id) {
        return obatRepository.findById(id).orElse(null);
    }

    public Obat addObat(Obat obat) {
        return obatRepository.save(obat);
    }

    public Obat updateObat(int id, Obat obat) {
        obat.setId(id);
        return obatRepository.save(obat);
    }

    public void deleteObat(int id) {
        obatRepository.deleteById(id);
    }
}
