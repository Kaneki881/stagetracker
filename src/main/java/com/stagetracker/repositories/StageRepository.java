package com.stagetracker.repositories;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.entities.Tuteur;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StageRepository extends GenericRepository<Stage, Integer> {
    List<Stage> findByTuteur(Tuteur tuteur);
    List<Stage> findByStatut(StatutStage statut);
}