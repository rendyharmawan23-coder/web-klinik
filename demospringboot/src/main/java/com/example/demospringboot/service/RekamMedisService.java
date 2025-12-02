package com.example.demospringboot.service;

import com.example.demospringboot.entity.RekamMedis;
import com.example.demospringboot.repository.RekamMedisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RekamMedisService {

    @Autowired
    private RekamMedisRepository rekamMedisRepository;

    public List<RekamMedis> getAllRekamMedis() {
        return rekamMedisRepository.findAll();
    }

    public RekamMedis getRekamMedisById(int id) {
        return rekamMedisRepository.findById(id).orElse(null);
    }

    public RekamMedis addRekamMedis(RekamMedis rekamMedis) {
        return rekamMedisRepository.save(rekamMedis);
    }

    public RekamMedis updateRekamMedis(int id, RekamMedis rekamMedis) {
        rekamMedis.setId(id);
        return rekamMedisRepository.save(rekamMedis);
    }

    public void deleteRekamMedis(int id) {
        rekamMedisRepository.deleteById(id);
    }
}
