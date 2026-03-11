package com.example.DonHang.repo;

import com.example.BacSi2.ulti.HibernateConfig;
import com.example.DonHang.model.DonHang;

import org.hibernate.Session;

import java.util.List;

public class DonHangRepository {
    Session session = null;
    public DonHangRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<DonHang> getAll() {
        return session.createQuery("select dh from DonHang dh").list();
    }
    public DonHang GetById(Integer id) {
        return session.find(DonHang.class,id);
    }
    public void donHangThem(DonHang dh) {
        try{
            session.getTransaction().begin();
            session.save(dh);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void donHangSua(DonHang dh) {
        try{
            session.getTransaction().begin();
            session.merge(dh);
            session.getTransaction().commit();
        }catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    public void donHangXoa(Integer id) {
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
