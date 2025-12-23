package com.stagetracker.services;

import com.stagetracker.entities.Rapport;
import com.stagetracker.repositories.RapportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RapportService {

    private final RapportRepository rapportRepository;

    public List<Rapport> findAll() {
        return rapportRepository.findAll();
    }

    public Rapport findById(Integer id) {  // Changed Long to Integer
        return rapportRepository.findById(id).orElse(null);
    }

    public List<Rapport> findByStageId(Integer stageId) {  // Changed Long to Integer
        return rapportRepository.findByStageId(stageId);
    }

    public Rapport save(Rapport rapport) {
        return rapportRepository.save(rapport);
    }

    public void delete(Rapport rapport) {
        rapportRepository.delete(rapport);
    }

    public void deleteById(Integer id) {  // Changed Long to Integer
        rapportRepository.deleteById(id);
    }
}