package com.stagetracker.repositories;

import com.stagetracker.entities.Evaluation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EvaluationRepository extends GenericRepository<Evaluation, Integer> {
    List<Evaluation> findByStageId(Integer stageId);  // Add this method
}