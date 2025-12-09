package com.stagetracker.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "evaluations")
public class Evaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "stage_id")
    private Stage stage;

    private String critere;

    private double note;   // 0–20
    private double poids;  // coefficient


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }

    public String getCritere() { return critere; }
    public void setCritere(String critere) { this.critere = critere; }

    public double getNote() { return note; }
    public void setNote(double note) { this.note = note; }

    public double getPoids() { return poids; }
    public void setPoids(double poids) { this.poids = poids; }
}
