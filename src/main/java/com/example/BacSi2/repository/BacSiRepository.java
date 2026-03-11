package com.example.BacSi2.repository;

import com.example.BacSi2.model.BacSi;
import com.example.BacSi2.ulti.HibernateConfig;
import org.hibernate.Session;

import java.util.List;

public class BacSiRepository {
    Session session = null;

    public BacSiRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<BacSi> getAll() {
        return session.createQuery("select bs from BacSi bs").list();
    }
    public BacSi getById(Integer id) {
        return session.find(BacSi.class, id);
    }
    public void themBacSi(BacSi bs) {
        try{
            session.getTransaction().begin();
            session.save(bs);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void suaBacSi(BacSi bs) {
        try{
            session.getTransaction().begin();
            session.merge(bs);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void xoaBacSi(Integer id) {
        try{
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
