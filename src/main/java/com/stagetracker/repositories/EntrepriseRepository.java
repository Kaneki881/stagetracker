package com.stagetracker.repositories;

import com.stagetracker.entities.Entreprise;

public class EntrepriseRepository extends BaseRepository<Entreprise> {
    public EntrepriseRepository() {
        super(Entreprise.class);
    }
}
