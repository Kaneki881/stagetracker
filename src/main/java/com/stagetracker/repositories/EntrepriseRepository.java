package com.stagetracker.repositories;

import com.stagetracker.entities.Entreprise;

public interface EntrepriseRepository extends GenericRepository<Entreprise, Integer> {
    Entreprise findById(Long id);

    Entreprise findByName(Long name);

    Entreprise findByName(String name);
}