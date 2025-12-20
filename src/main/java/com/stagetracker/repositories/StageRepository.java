package com.stagetracker.repositories;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import java.util.List;

public interface StageRepository extends GenericRepository<Stage, Integer> {
    List<Stage> findByEntreprise(Long entrepriseId);
    List<Stage> findByTuteur(Long tuteurId);
    List<Stage> findByStatut(StatutStage statut);
}
