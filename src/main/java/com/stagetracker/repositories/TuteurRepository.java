package com.stagetracker.repositories;

import com.stagetracker.entities.Tuteur;
import org.hibernate.Session;

import java.util.List;

public class TuteurRepository extends BaseRepository<Tuteur> {

    public TuteurRepository() {
        super(Tuteur.class);
    }

    public List<Tuteur> findByEntreprise(Integer entrepriseId) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        List<Tuteur> list = s.createQuery(
                        "from Tuteur where entreprise.id = :id", Tuteur.class)
                .setParameter("id", entrepriseId)
                .list();

        s.close();
        return list;
    }

    public Tuteur findByEmail(String email) {
        Session s = com.stagetracker.config.HibernateUtil.getSessionFactory().openSession();
        Tuteur t = s.createQuery("from Tuteur where email = :email", Tuteur.class)
                .setParameter("email", email)
                .uniqueResult();
        s.close();
        return t;
    }
}
