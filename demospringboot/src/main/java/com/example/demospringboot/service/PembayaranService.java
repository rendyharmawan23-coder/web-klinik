package com.example.demospringboot.service;

import com.example.demospringboot.entity.Pembayaran;
import com.example.demospringboot.repository.PembayaranRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PembayaranService {

    @Autowired
    private PembayaranRepository pembayaranRepository;

    public List<Pembayaran> findAll() {
        return pembayaranRepository.findAll();
    }

    public Pembayaran save(Pembayaran pembayaran) {
        return pembayaranRepository.save(pembayaran);
    }

    public Optional<Pembayaran> findById(int id) {
        return pembayaranRepository.findById(id);
    }

    public void deleteById(int id) {
        pembayaranRepository.deleteById(id);
    }

    public List<Pembayaran> findByPendaftaranId(int pendaftaranId) {
        return pembayaranRepository.findByPendaftaranId(pendaftaranId);
    }
}
