package com.stagetracker.repositories;

import com.stagetracker.entities.Rapport;
import java.util.List;

public interface RapportRepository extends GenericRepository<Rapport, Integer> {
    Rapport findById(Long id);

    List<Rapport> findByStage(Long stageId);
}
