package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Stagiaire;
import com.stagetracker.repositories.StagiaireRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StagiaireRepositoryImpl implements StagiaireRepository {

    @Override
    public void save(Stagiaire s) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(s);
        tx.commit();
        session.close();
    }

    @Override
    public void update(Stagiaire s) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(s);
        tx.commit();
        session.close();
    }

    @Override
    public void delete(Stagiaire s) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.remove(s);
        tx.commit();
        session.close();
    }

    @Override
    public Stagiaire findById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Stagiaire s = session.get(Stagiaire.class, id);
        session.close();
        return s;
    }

    @Override
    public List<Stagiaire> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Stagiaire> list = session.createQuery("from Stagiaire", Stagiaire.class).list();
        session.close();
        return list;
    }

    @Override
    public Stagiaire findByEmail(String email) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Stagiaire s = session.createQuery("from Stagiaire st where st.email = :email", Stagiaire.class)
                .setParameter("email", email)
                .uniqueResult();
        session.close();
        return s;
    }
}
