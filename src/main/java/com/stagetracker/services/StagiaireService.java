package com.stagetracker.services;

import com.stagetracker.entities.Stagiaire;
import com.stagetracker.repositories.StagiaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StagiaireService {

    private final StagiaireRepository stagiaireRepository;

    public List<Stagiaire> findAll() {
        return stagiaireRepository.findAll();
    }

    public Stagiaire findById(Integer id) {  // Changed Long to Integer
        return stagiaireRepository.findById(id).orElse(null);
    }

    public Stagiaire save(Stagiaire stagiaire) {
        return stagiaireRepository.save(stagiaire);
    }

    public void delete(Stagiaire stagiaire) {
        stagiaireRepository.delete(stagiaire);
    }

    public void deleteById(Integer id) {  // Changed Long to Integer
        stagiaireRepository.deleteById(id);
    }
}