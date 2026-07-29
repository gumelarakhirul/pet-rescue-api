package com.community.petrescue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "RESCUES_0920240027", schema = "dbo")
public class Rescue {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRescue")
    private Integer idRescue;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "idPet")
    private Pet pet;
    @Column(name = "lngLoc", nullable = false, length = 50)
    private String lngLoc;
    @Column(name = "latLoc", nullable = false, length = 50)
    private String latLoc;

    public Integer getIdRescue() { return idRescue; }
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
    public String getLngLoc() { return lngLoc; }
    public void setLngLoc(String lngLoc) { this.lngLoc = lngLoc; }
    public String getLatLoc() { return latLoc; }
    public void setLatLoc(String latLoc) { this.latLoc = latLoc; }
}
