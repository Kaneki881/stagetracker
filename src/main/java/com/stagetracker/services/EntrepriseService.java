package com.stagetracker.services;

import com.stagetracker.entities.Entreprise;
import com.stagetracker.repositories.EntrepriseRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;

    public List<Entreprise> findAll() {
        return entrepriseRepository.findAll();
    }

    public Entreprise findById(Long id) {
        return entrepriseRepository.findById(id).orElse(null);
    }

    public Entreprise save(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    public void delete(Entreprise entreprise) {
        entrepriseRepository.delete(entreprise);
    }

    public void deleteById(@NonNull Long id) {
        entrepriseRepository.deleteById(id);
    }
}