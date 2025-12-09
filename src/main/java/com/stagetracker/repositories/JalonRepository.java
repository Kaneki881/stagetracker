package com.stagetracker.repositories;

import com.stagetracker.entities.Jalon;
import org.hibernate.Session;

import java.util.List;

public class JalonRepository extends BaseRepository<Jalon> {

    public JalonRepository() {
        super(Jalon.class);
    }

    public List<Jalon> findByStage(Integer stageId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Jalon> list = s.createQuery(
                        "from Jalon where stage.id = :id", Jalon.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }
}
