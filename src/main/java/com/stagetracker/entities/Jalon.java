package com.stagetracker.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "jalons")
public class Jalon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    private String titre;
    private LocalDate date;

    // Getters & setters
    public Long getId() { return id; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
