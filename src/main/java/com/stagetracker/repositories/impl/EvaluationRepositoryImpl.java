package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Evaluation;
import com.stagetracker.repositories.EvaluationRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class EvaluationRepositoryImpl implements EvaluationRepository {

    @Override
    public void save(Evaluation e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(e);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Evaluation e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(e);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Evaluation e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(e);
        tx.commit();
        s.close();
    }

    @Override
    public Evaluation findById(Integer id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Evaluation e = s.get(Evaluation.class, id);
        s.close();
        return e;
    }

    @Override
    public List<Evaluation> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Evaluation> list = s.createQuery("from Evaluation", Evaluation.class).list();
        s.close();
        return list;
    }

    @Override
    public List<Evaluation> findByStage(Long stageId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Evaluation> list = s.createQuery(
                        "from Evaluation ev where ev.stage.id = :id", Evaluation.class)
                .setParameter("id", stageId)
                .list();
        s.close();
        return list;
    }

}