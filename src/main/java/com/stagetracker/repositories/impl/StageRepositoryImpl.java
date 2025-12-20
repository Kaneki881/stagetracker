package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Stage;
import com.stagetracker.entities.StatutStage;
import com.stagetracker.repositories.StageRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class StageRepositoryImpl implements StageRepository {

    @Override
    public void save(Stage stage) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(stage);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Stage stage) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(stage);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Stage stage) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(stage);
        tx.commit();
        s.close();
    }

    @Override
    public Stage findById(Integer id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Stage stage = s.get(Stage.class, id);
        s.close();
        return stage;
    }

    @Override
    public List<Stage> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery("from Stage", Stage.class).list();
        s.close();
        return list;
    }

    @Override
    public List<Stage> findByEntreprise(Long entrepriseId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery("from Stage st where st.stagiaire.entreprise.id = :id", Stage.class)
                .setParameter("id", entrepriseId)
                .list();
        s.close();
        return list;
    }

    @Override
    public List<Stage> findByTuteur(Long tuteurId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery("from Stage st where st.tuteur.id = :id", Stage.class)
                .setParameter("id", tuteurId)
                .list();
        s.close();
        return list;
    }

    @Override
    public List<Stage> findByStatut(StatutStage statut) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Stage> list = s.createQuery("from Stage st where st.statut = :statut", Stage.class)
                .setParameter("statut", statut)
                .list();
        s.close();
        return list;
    }
}
