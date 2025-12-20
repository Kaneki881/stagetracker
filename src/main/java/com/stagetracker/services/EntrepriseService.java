package com.stagetracker.services;

import com.stagetracker.entities.Entreprise;
import com.stagetracker.repositories.EntrepriseRepository;
import com.stagetracker.repositories.impl.EntrepriseRepositoryImpl;

import java.util.List;

public class EntrepriseService {

    private final EntrepriseRepository repo = new EntrepriseRepositoryImpl();

    public void save(Entreprise e) {
        repo.save(e);
    }

    public void delete(Entreprise e) {
        repo.delete(e);
    }

    public List<Entreprise> findAll() {
        return repo.findAll();
    }

    public Entreprise findByName(String name) {
        return repo.findByName(name);
    }
}
