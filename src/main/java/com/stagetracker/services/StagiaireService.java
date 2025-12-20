package com.stagetracker.services;

import com.stagetracker.entities.Stagiaire;
import com.stagetracker.repositories.StagiaireRepository;
import com.stagetracker.repositories.impl.StagiaireRepositoryImpl;

import java.util.List;

public class StagiaireService {

    private final StagiaireRepository repo = new StagiaireRepositoryImpl();

    public void save(Stagiaire s) {
        if (repo.findByEmail(s.getEmail()) != null)
            throw new IllegalArgumentException("Email déjà utilisé");
        repo.save(s);
    }

    public void delete(Stagiaire s) {
        repo.delete(s);
    }

    public List<Stagiaire> findAll() {
        return repo.findAll();
    }

    public Stagiaire findByEmail(String email) {
        return repo.findByEmail(email);
    }
}
