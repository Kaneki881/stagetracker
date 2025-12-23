package com.stagetracker.services;

import com.stagetracker.entities.Jalon;
import com.stagetracker.repositories.JalonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class JalonService {

    private final JalonRepository jalonRepository;

    public List<Jalon> findAll() {
        return jalonRepository.findAll();
    }

    public Jalon findById(Integer id) {  // Changed Long to Integer
        return jalonRepository.findById(id).orElse(null);
    }

    public List<Jalon> findByStageId(Integer stageId) {  // Changed Long to Integer
        return jalonRepository.findByStageId(stageId);
    }

    public Jalon save(Jalon jalon) {
        return jalonRepository.save(jalon);
    }

    public void delete(Jalon jalon) {
        jalonRepository.delete(jalon);
    }

    public void deleteById(Integer id) {  // Changed Long to Integer
        jalonRepository.deleteById(id);
    }
}