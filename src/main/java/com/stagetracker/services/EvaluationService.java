package com.stagetracker.services;

import com.stagetracker.entities.Evaluation;
import com.stagetracker.repositories.EvaluationRepository;
import com.stagetracker.repositories.impl.EvaluationRepositoryImpl;

import java.util.List;

public class EvaluationService {

    private final EvaluationRepository repo = new EvaluationRepositoryImpl();

    public void save(Evaluation e) {
        if (e.getNote() < 0 || e.getNote() > 20)
            throw new IllegalArgumentException("Note invalide");
        repo.save(e);
    }

    public List<Evaluation> findByStage(Long stageId) {
        return repo.findByStage(stageId);
    }

    public double calculerMoyenne(Long stageId) {
        List<Evaluation> evals = repo.findByStage(stageId);
        double total = 0, poids = 0;

        for (Evaluation e : evals) {
            total += e.getNote() * e.getPoids();
            poids += e.getPoids();
        }
        return poids == 0 ? 0 : total / poids;
    }

}
