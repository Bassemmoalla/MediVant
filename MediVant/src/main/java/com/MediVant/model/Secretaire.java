package com.MediVant.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.Date;
@Entity
@Table(name = "Secretaire")
@Data
public class Secretaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_secretaire")
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(unique = true, nullable = false)
    private String cin;

    @Column(name = "datenaiss", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;

    @Column(nullable = false)
    private String genre;

    @Column(unique = true, nullable = false)
    private String tlf;

    @Column(unique = true, nullable = false)
    private String email;

    private String adresse;

    public void setId(Long id) {
        this.id = id;
    }
}