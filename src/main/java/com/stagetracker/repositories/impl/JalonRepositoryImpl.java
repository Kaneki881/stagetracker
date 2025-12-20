package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Jalon;
import com.stagetracker.repositories.JalonRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class JalonRepositoryImpl implements JalonRepository {

    @Override
    public void save(Jalon jalon) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(jalon);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Jalon jalon) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(jalon);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Jalon jalon) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(jalon);
        tx.commit();
        s.close();
    }

    @Override
    public Jalon findById(Integer id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Jalon j = s.get(Jalon.class, id);
        s.close();
        return j;
    }

    @Override
    public List<Jalon> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Jalon> list = s.createQuery("from Jalon", Jalon.class).list();
        s.close();
        return list;
    }

    @Override
    public List<Jalon> findByStage(Long stageId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Jalon> list = s.createQuery("from Jalon where stage.id = :id", Jalon.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }
}
