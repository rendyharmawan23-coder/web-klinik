package com.example.demospringboot.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pendaftaran")
public class Pendaftaran {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "pasien_id", nullable = false)
    private Pasien pasien;

    @ManyToOne
    @JoinColumn(name = "dokter_id", nullable = false)
    private Dokter dokter;

    @Column(name = "tanggal_daftar", nullable = false)
    private LocalDate tanggalDaftar;

    @Column(name = "diagnosa", length = 255)
    private String diagnosa; // Tambahkan field diagnosa

    public Pendaftaran() {}

    public Pendaftaran(Pasien pasien, Dokter dokter, LocalDate tanggalDaftar, String diagnosa) {
        this.pasien = pasien;
        this.dokter = dokter;
        this.tanggalDaftar = tanggalDaftar;
        this.diagnosa = diagnosa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pasien getPasien() {
        return pasien;
    }

    public void setPasien(Pasien pasien) {
        this.pasien = pasien;
    }

    public Dokter getDokter() {
        return dokter;
    }

    public void setDokter(Dokter dokter) {
        this.dokter = dokter;
    }

    public LocalDate getTanggalDaftar() {
        return tanggalDaftar;
    }

    public void setTanggalDaftar(LocalDate tanggalDaftar) {
        this.tanggalDaftar = tanggalDaftar;
    }

    public String getDiagnosa() {
        return diagnosa;
    }

    public void setDiagnosa(String diagnosa) {
        this.diagnosa = diagnosa;
    }
}
