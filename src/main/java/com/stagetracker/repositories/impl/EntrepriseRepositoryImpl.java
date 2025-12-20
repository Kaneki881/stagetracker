package com.stagetracker.repositories.impl;

import com.stagetracker.entities.Entreprise;
import com.stagetracker.repositories.EntrepriseRepository;
import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EntrepriseRepositoryImpl implements EntrepriseRepository {

    @Override
    public void save(Entreprise e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(e);
        tx.commit();
        s.close();
    }

    @Override
    public void update(Entreprise e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(e);
        tx.commit();
        s.close();
    }

    @Override
    public void delete(Entreprise e) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(e);
        tx.commit();
        s.close();
    }

    @Override
    public Entreprise findById(Integer integer) {
        return null;
    }

    @Override
    public Entreprise findById(Long id) {  // ✅ Changement ici
        Session s = HibernateUtil.getSessionFactory().openSession();
        Entreprise e = s.get(Entreprise.class, id);
        s.close();
        return e;
    }

    @Override
    public List<Entreprise> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<Entreprise> list = s.createQuery("from Entreprise", Entreprise.class).list();
        s.close();
        return list;
    }

    @Override
    public Entreprise findByName(Long name) {
        return null;
    }

    @Override
    public Entreprise findByName(String name) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Entreprise e = s.createQuery("from Entreprise e where e.nom = :name", Entreprise.class)
                .setParameter("name", name)
                .uniqueResult();
        s.close();
        return e;
    }
}
