package com.stagetracker.repositories;

import com.stagetracker.entities.Rapport;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RapportRepository extends GenericRepository<Rapport, Integer> {
    List<Rapport> findByStageId(Integer stageId);  // Add this method
}