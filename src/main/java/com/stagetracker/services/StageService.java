package com.stagetracker.services;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.repositories.StageRepository;
import com.stagetracker.repositories.impl.StageRepositoryImpl;

import java.util.List;

public class StageService {

    private final StageRepository repo = new StageRepositoryImpl();

    public void save(Stage stage) {

        if (stage.getDateDebut().isAfter(stage.getDateFin()))
            throw new IllegalArgumentException("Dates incohérentes");

        repo.save(stage);
    }

    public void update(Stage stage) {
        repo.update(stage);
    }

    public List<Stage> findAll() {
        return repo.findAll();
    }

    public List<Stage> findByStatut(StatutStage statut) {
        return repo.findByStatut(statut);
    }

    public List<Stage> findByTuteur(Long tuteurId) {
        return repo.findByTuteur(tuteurId);
    }

    public List<Stage> findByEntreprise(Long entrepriseId) {
        return repo.findByEntreprise(entrepriseId);
    }
}
