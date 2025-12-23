package com.stagetracker.repositories;

import com.stagetracker.entities.Stagiaire;
import org.springframework.stereotype.Repository;

@Repository
public interface StagiaireRepository extends GenericRepository<Stagiaire, Integer> {
    Stagiaire findByEmail(String email);
}