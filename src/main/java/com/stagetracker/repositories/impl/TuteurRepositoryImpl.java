package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Tuteur;
import com.stagetracker.repositories.TuteurRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class TuteurRepositoryImpl implements TuteurRepository {

    @Override
    public void save(Tuteur t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(t);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Tuteur t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(t);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Tuteur t) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(t);
        tx.commit();
        s.close();
    }

    @Override
    public Tuteur findById(Integer id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Tuteur t = s.get(Tuteur.class, id);
        s.close();
        return t;
    }

    @Override
    public List<Tuteur> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Tuteur> list = s.createQuery("from Tuteur", Tuteur.class).list();
        s.close();
        return list;
    }

    @Override
    public Tuteur findByEmail(String email) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Tuteur t = s.createQuery("from Tuteur t where t.email = :email", Tuteur.class)
                .setParameter("email", email)
                .uniqueResult();
        s.close();
        return t;
    }

    @Override
    public List<Tuteur> findByEntreprise(Long entrepriseId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Tuteur> list = s.createQuery(
                        "from Tuteur t where t.entreprise.id = :id", Tuteur.class)
                .setParameter("id", entrepriseId)
                .list();
        s.close();
        return list;
    }
}
