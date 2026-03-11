package com.example.BacSi2.repository;

import com.example.BacSi2.model.BacSi;
import com.example.BacSi2.model.BenhVien;
import com.example.BacSi2.ulti.HibernateConfig;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.List;

public class BenhVienRepository {
    Session session = null;

    public BenhVienRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<BenhVien> getAll() {
        return session.createQuery("select bv from BenhVien bv").list();
    }
    public BenhVien getById(Integer id) {
        return session.find(BenhVien.class, id);
    }
    public void themBenhVien(BenhVien bv) {
        try{
            session.getTransaction().begin();
            session.save(bv);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void suaBenhVien(BenhVien bv) {
        try{
            session.getTransaction().begin();
            session.merge(bv);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void xoaBenhVien(Integer id) {
        try{
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public List<BenhVien> TESTOUT(){
        Query query = session.createQuery("select bv from BenhVien bv");
        return query.getResultList();
    }
}
