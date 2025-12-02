package com.example.demospringboot.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rekam_medis")
public class RekamMedis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "pendaftaran_id", nullable = false)
    private Pendaftaran pendaftaran;

    @Column(name = "diagnosa", nullable = false)
    private String diagnosa;

    @Column(name = "tindakan", nullable = false)
    private String tindakan;

    public RekamMedis() {}

    public RekamMedis(Pendaftaran pendaftaran, String diagnosa, String tindakan) {
        this.pendaftaran = pendaftaran;
        this.diagnosa = diagnosa;
        this.tindakan = tindakan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pendaftaran getPendaftaran() {
        return pendaftaran;
    }

    public void setPendaftaran(Pendaftaran pendaftaran) {
        this.pendaftaran = pendaftaran;
    }

    public String getDiagnosa() {
        return diagnosa;
    }

    public void setDiagnosa(String diagnosa) {
        this.diagnosa = diagnosa;
    }

    public String getTindakan() {
        return tindakan;
    }

    public void setTindakan(String tindakan) {
        this.tindakan = tindakan;
    }
}
