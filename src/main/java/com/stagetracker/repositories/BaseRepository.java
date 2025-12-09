package com.stagetracker.repositories;

import com.stagetracker.config.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public abstract class BaseRepository<T> {

    private final Class<T> entityClass;

    protected BaseRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public void save(T entity) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.persist(entity);
        tx.commit();
        s.close();
    }

    public void update(T entity) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.merge(entity);
        tx.commit();
        s.close();
    }

    public void delete(T entity) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        s.remove(entity);
        tx.commit();
        s.close();
    }

    public T findById(Integer id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        T obj = s.get(entityClass, id);
        s.close();
        return obj;
    }

    public List<T> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<T> list = s.createQuery("from " + entityClass.getSimpleName(), entityClass).list();
        s.close();
        return list;
    }
}
