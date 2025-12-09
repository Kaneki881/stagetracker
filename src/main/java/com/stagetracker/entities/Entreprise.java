package com.stagetracker.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "entreprises")
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nom;

    private String ville;

    @OneToMany(mappedBy = "entreprise")
    private List<Tuteur> tuteurs;

    // Getters & Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public List<Tuteur> getTuteurs() { return tuteurs; }
    public void setTuteurs(List<Tuteur> tuteurs) { this.tuteurs = tuteurs; }
}
