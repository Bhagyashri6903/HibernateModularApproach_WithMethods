package com.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;

import com.entities.Employee;

public class UpdateDao {

    SessionFactory sf;

    public UpdateDao() {
        Configuration cfg = new Configuration().configure();
        cfg.addAnnotatedClass(Employee.class);
        sf = cfg.buildSessionFactory();
    }

    public boolean updateEmployee(Employee emp) {
        Transaction tr = null;
        boolean updated = false;
        try (Session session = sf.openSession()) {
            tr = session.beginTransaction();
            session.update(emp);
            tr.commit();
            updated = true;
        } catch (Exception e) {
            if (tr != null) tr.rollback();
            e.printStackTrace();
        }
        return updated;
    }
}
