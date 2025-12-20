package com.stagetracker.services;

import com.stagetracker.entities.Jalon;
import com.stagetracker.repositories.JalonRepository;
import java.util.List;

public class JalonService {

    private JalonRepository repo = new JalonRepository() {
        @Override
        public void save(Jalon entity) {

        }

        @Override
        public void update(Jalon entity) {

        }

        @Override
        public void delete(Jalon entity) {

        }

        @Override
        public Jalon findById(Integer integer) {
            return null;
        }

        @Override
        public List<Jalon> findAll() {
            return List.of();
        }

        @Override
        public List<Jalon> findByStage(Long stageId) {
            return List.of();
        }
    };

    // Changer Integer → Long
    public List<Jalon> findByStage(Long stageId) {
        return repo.findByStage(stageId);
    }
}
