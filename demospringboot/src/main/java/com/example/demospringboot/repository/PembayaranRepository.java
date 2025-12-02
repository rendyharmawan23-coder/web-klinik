package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Pembayaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PembayaranRepository extends JpaRepository<Pembayaran, Integer> {
    List<Pembayaran> findByPendaftaranId(int pendaftaranId);
}
