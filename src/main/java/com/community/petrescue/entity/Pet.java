package com.community.petrescue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PETS_0920240027", schema = "dbo")
public class Pet {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPet")
    private Integer idPet;
    @Column(name = "namaPet", nullable = false, length = 100)
    private String namaPet;
    @Column(name = "jenisPet", nullable = false, length = 50)
    private String jenisPet;
    @Column(name = "statusPet", nullable = false, length = 50)
    private String statusPet;
    @Column(name = "fotoPet", length = 255)
    private String fotoPet;

    public Integer getIdPet() { return idPet; }
    public String getNamaPet() { return namaPet; }
    public void setNamaPet(String namaPet) { this.namaPet = namaPet; }
    public String getJenisPet() { return jenisPet; }
    public void setJenisPet(String jenisPet) { this.jenisPet = jenisPet; }
    public String getStatusPet() { return statusPet; }
    public void setStatusPet(String statusPet) { this.statusPet = statusPet; }
    public String getFotoPet() { return fotoPet; }
    public void setFotoPet(String fotoPet) { this.fotoPet = fotoPet; }
}
