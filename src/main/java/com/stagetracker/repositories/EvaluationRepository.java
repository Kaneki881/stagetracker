package com.stagetracker.repositories;

import com.stagetracker.entities.Evaluation;
import org.hibernate.Session;

import java.util.List;

public class EvaluationRepository extends BaseRepository<Evaluation> {

    public EvaluationRepository() {
        super(Evaluation.class);
    }

    public List<Evaluation> findByStage(Integer stageId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Evaluation> list = s.createQuery(
                        "from Evaluation where stage.id = :id", Evaluation.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }
}
