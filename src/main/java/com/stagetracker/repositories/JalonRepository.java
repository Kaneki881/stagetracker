package com.stagetracker.repositories;

import com.stagetracker.entities.Jalon;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JalonRepository extends GenericRepository<Jalon, Integer> {
    List<Jalon> findByStageId(Integer stageId);  // Add this method
}