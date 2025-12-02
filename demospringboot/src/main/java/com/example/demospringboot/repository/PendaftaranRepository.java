package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Pendaftaran;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PendaftaranRepository extends JpaRepository<Pendaftaran, Integer> {
 
    List<Pendaftaran> findByPasienId(int pasienId);
    List<Pendaftaran> findByPasienEmail(String email);
}
