package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Rapport;
import com.stagetracker.repositories.RapportRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class RapportRepositoryImpl implements RapportRepository {

    @Override
    public void save(Rapport r) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(r);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Rapport r) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(r);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Rapport r) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(r);
        tx.commit();
        s.close();
    }

    @Override
    public Rapport findById(Integer integer) {
        return null;
    }

    @Override
    public Rapport findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Rapport r = s.get(Rapport.class, id);
        s.close();
        return r;
    }

    @Override
    public List<Rapport> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Rapport> list = s.createQuery("from Rapport", Rapport.class).list();
        s.close();
        return list;
    }

    @Override
    public List<Rapport> findByStage(Long stageId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Rapport> list = s.createQuery(
                        "from Rapport r where r.stage.id = :id", Rapport.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }
}
