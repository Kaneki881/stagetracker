package com.stagetracker.services;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.entities.Tuteur;
import com.stagetracker.repositories.StageRepository;
import com.stagetracker.repositories.TuteurRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StageService {

    private final StageRepository stageRepository;
    private final TuteurRepository tuteurRepository;

    public List<Stage> findAll() {
        return stageRepository.findAll();
    }

    public Stage findById(Integer id) {
        return stageRepository.findById(id).orElse(null);
    }

    public List<Stage> findByStatut(StatutStage statut) {
        if (statut == null) {
            return findAll();
        }
        return stageRepository.findByStatut(statut);
    }

    public List<Stage> findByTuteur(@NonNull Long tuteurId) {
        Tuteur tuteur = tuteurRepository.findById(tuteurId).orElse(null);
        if (tuteur == null) {
            return List.of();  // Return empty list if tuteur not found
        }
        return stageRepository.findByTuteur(tuteur);
    }

    public Stage save(Stage stage) {
        return stageRepository.save(stage);
    }

    public void delete(Stage stage) {
        stageRepository.delete(stage);
    }

    public void deleteById(Integer id) {
        stageRepository.deleteById(id);
    }
}