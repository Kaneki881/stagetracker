package com.stagetracker.repositories;

import com.stagetracker.entities.Rapport;
import org.hibernate.Session;

import java.util.List;

public class RapportRepository extends BaseRepository<Rapport> {

    public RapportRepository() {
        super(Rapport.class);
    }

    public List<Rapport> findByStage(Integer stageId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Rapport> list = s.createQuery(
                        "from Rapport where stage.id = :id", Rapport.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }
}
