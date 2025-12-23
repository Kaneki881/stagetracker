package com.stagetracker.repositories;

import com.stagetracker.entities.Tuteur;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface TuteurRepository extends GenericRepository<Tuteur, Long> {
    List<Tuteur> findByEntrepriseId(Long entrepriseId);
}