package com.stagetracker.services;

import com.stagetracker.entities.Tuteur;
import com.stagetracker.repositories.TuteurRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TuteurService {

    private final TuteurRepository tuteurRepository;

    public List<Tuteur> findAll() {
        return tuteurRepository.findAll();
    }

    public Tuteur findById(@NonNull Long id) {
        return tuteurRepository.findById(id).orElse(null);
    }

    public Tuteur save(Tuteur tuteur) {
        return tuteurRepository.save(tuteur);
    }

    public void delete(Tuteur tuteur) {
        tuteurRepository.delete(tuteur);
    }

    public void deleteById(@NonNull Long id) {
        tuteurRepository.deleteById(id);
    }
}