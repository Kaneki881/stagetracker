package com.stagetracker.repositories;

import com.stagetracker.entities.Stagiaire;
import org.hibernate.Session;
import java.util.List;

public class StagiaireRepository extends BaseRepository<Stagiaire> {

    public StagiaireRepository() {
        super(Stagiaire.class);
    }

    public Stagiaire findByEmail(String email) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        Stagiaire st = s.createQuery("from Stagiaire where email = :email", Stagiaire.class)
                .setParameter("email", email)
                .uniqueResult();
        s.close();
        return st;
    }
}
