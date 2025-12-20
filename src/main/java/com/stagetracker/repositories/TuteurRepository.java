package com.stagetracker.repositories;

import com.stagetracker.entities.Tuteur;
import java.util.List;

public interface TuteurRepository extends GenericRepository<Tuteur, Integer> {
    Tuteur findByEmail(String email);
    List<Tuteur> findByEntreprise(Long entrepriseId);
}