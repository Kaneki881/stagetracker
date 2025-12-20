package com.stagetracker.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    private String critere;
    private double note;
    private double poids;

    // Getters & setters
    public Long getId() { return id; }
    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }
    public String getCritere() { return critere; }
    public void setCritere(String critere) { this.critere = critere; }
    public double getNote() { return note; }
    public void setNote(double note) { this.note = note; }
    public double getPoids() { return poids; }
    public void setPoids(double poids) { this.poids = poids; }
}
