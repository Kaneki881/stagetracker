package com.stagetracker.repositories;

import com.stagetracker.entities.Stagiaire;

public interface StagiaireRepository extends GenericRepository<Stagiaire, Integer> {
    Stagiaire findByEmail(String email);
}