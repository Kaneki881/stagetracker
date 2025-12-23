package com.stagetracker.services;

import com.stagetracker.entities.Evaluation;
import com.stagetracker.repositories.EvaluationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EvaluationService {

    private final EvaluationRepository evaluationRepository;

    public List<Evaluation> findAll() {
        return evaluationRepository.findAll();
    }

    public Evaluation findById(Integer id) {  // Changed Long to Integer
        return evaluationRepository.findById(id).orElse(null);
    }

    public List<Evaluation> findByStageId(Integer stageId) {  // Changed Long to Integer
        return evaluationRepository.findByStageId(stageId);
    }

    public Evaluation save(Evaluation evaluation) {
        return evaluationRepository.save(evaluation);
    }

    public void delete(Evaluation evaluation) {
        evaluationRepository.delete(evaluation);
    }

    public void deleteById(Integer id) {  // Changed Long to Integer
        evaluationRepository.deleteById(id);
    }
}