package com.example.demospringboot.repository;

import com.example.demospringboot.entity.RekamMedis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RekamMedisRepository extends JpaRepository<RekamMedis, Integer> {
}
