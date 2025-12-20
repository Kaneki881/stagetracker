package com.stagetracker.services;

import com.stagetracker.entities.Tuteur;
import com.stagetracker.repositories.TuteurRepository;
import com.stagetracker.repositories.impl.TuteurRepositoryImpl;

import java.util.List;

public class TuteurService {

    private final TuteurRepository repo = new TuteurRepositoryImpl();

    public void save(Tuteur t) {
        repo.save(t);
    }

    public void delete(Tuteur t) {
        repo.delete(t);
    }

    public List<Tuteur> findAll() {
        return repo.findAll();
    }

    public Tuteur findByEmail(String email) {
        return repo.findByEmail(email);
    }

    public List<Tuteur> findByEntreprise(Long entrepriseId) {
        return repo.findByEntreprise(entrepriseId);
    }
}
