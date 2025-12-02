package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Dokter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DokterRepository extends JpaRepository<Dokter, Integer> { 

}
