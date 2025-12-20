package com.stagetracker.services;

import com.stagetracker.entities.Evaluation;
import com.stagetracker.entities.Rapport;
import com.stagetracker.repositories.RapportRepository;
import com.stagetracker.repositories.impl.RapportRepositoryImpl;

import java.util.List;

public class RapportService {

    private final RapportRepository repo = new RapportRepositoryImpl();

    public void save(Rapport r) {
        repo.save(r);
    }

    public List<Rapport> findByStage(Long stageId) {
        return repo.findByStage(stageId);
    }
}
