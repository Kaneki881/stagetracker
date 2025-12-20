package com.stagetracker.repositories;

import com.stagetracker.entities.Jalon;
import java.util.List;

public interface JalonRepository extends GenericRepository<Jalon, Integer> {
    List<Jalon> findByStage(Long stageId);
}
