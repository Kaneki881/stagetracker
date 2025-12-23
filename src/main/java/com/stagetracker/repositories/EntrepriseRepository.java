package com.stagetracker.repositories;

import com.stagetracker.entities.Entreprise;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntrepriseRepository extends GenericRepository<Entreprise, Long> {
    // Remove all custom methods - GenericRepository already provides findById!
    // If you need to search by name, use 'nom' (the actual property name):
    List<Entreprise> findByNom(String nom);
}