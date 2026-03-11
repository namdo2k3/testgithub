package com.example.DonHang.repo;

import com.example.BacSi2.ulti.HibernateConfig;
import com.example.DonHang.model.DonHang;
import com.example.DonHang.model.MonAn;
import org.hibernate.Session;

import java.util.List;

public class MonAnRepository {
    Session session = null;
    public MonAnRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<MonAn> getAll() {
        return session.createQuery("select ma from MonAn ma").list();
    }
    public MonAn GetById(Integer id) {
        return session.find(MonAn.class,id);
    }
    public void MonAnThem(MonAn ma) {
        try{
            session.getTransaction().begin();
            session.save(ma);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void MonAnSua(MonAn ma) {
        try{
            session.getTransaction().begin();
            session.merge(ma);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void MonAnXoa(Integer id) {
        try{
            session.getTransaction().begin();
            session.delete(this.GetById(id));
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
