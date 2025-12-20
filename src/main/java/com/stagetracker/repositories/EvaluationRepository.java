package com.stagetracker.repositories;

import com.stagetracker.entities.Evaluation;
import java.util.List;

public interface EvaluationRepository extends GenericRepository<Evaluation, Integer> {
    List<Evaluation> findByStage(Long stageId);
}