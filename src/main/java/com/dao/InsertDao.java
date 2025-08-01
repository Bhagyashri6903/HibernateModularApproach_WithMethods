package com.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;

import com.entities.Employee;

public class InsertDao {

    SessionFactory sf;

    public InsertDao() {
        Configuration cfg = new Configuration().configure();
        cfg.addAnnotatedClass(Employee.class);
        sf = cfg.buildSessionFactory();
    }

    public void insertEmployee(Employee emp) {
        Transaction tr = null;
        try (Session session = sf.openSession()) {
            tr = session.beginTransaction();
            session.save(emp);
            tr.commit();
        } catch (Exception e) {
            if (tr != null) tr.rollback();
            e.printStackTrace();
        }
    }
}
