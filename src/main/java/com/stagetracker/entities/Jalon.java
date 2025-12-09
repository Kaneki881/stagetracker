package com.stagetracker.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "jalons")
public class Jalon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "stage_id")
    private Stage stage;

    private String titre;

    private LocalDate date;


    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Stage getStage() { return stage; }
    public void setStage(Stage stage) { this.stage = stage; }

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
