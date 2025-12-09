package com.stagetracker.repositories;

import com.stagetracker.entities.Stage;
import org.hibernate.Session;

import java.util.List;

public class StageRepository extends BaseRepository<Stage> {

    public StageRepository() {
        super(Stage.class);
    }

    public List<Stage> findByStatut(String statut) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery(
                        "from Stage where statut = :st", Stage.class)
                .setParameter("st", statut)
                .list();
        s.close();
        return list;
    }

    public List<Stage> findByEntreprise(Integer entrepriseId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery(
                        "from Stage where tuteur.entreprise.id = :id", Stage.class)
                .setParameter("id", entrepriseId)
                .list();
        s.close();
        return list;
    }

    public List<Stage> findByTuteur(Integer tuteurId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery(
                        "from Stage where tuteur.id = :id", Stage.class)
                .setParameter("id", tuteurId)
                .list();
        s.close();
        return list;
    }
}
