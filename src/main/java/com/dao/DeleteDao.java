package com.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;

import com.entities.Employee;

public class DeleteDao {

    SessionFactory sf;

    public DeleteDao() {
        Configuration cfg = new Configuration().configure();
        cfg.addAnnotatedClass(Employee.class);
        sf = cfg.buildSessionFactory();
    }

    public boolean deleteEmployeeById(int empId) {
        Transaction tr = null;
        boolean isDeleted = false;

        try (Session session = sf.openSession()) {
            tr = session.beginTransaction();

            
            Employee emp = session.get(Employee.class, empId);
            if (emp != null) {
                session.delete(emp);  
                isDeleted = true;
            }

            tr.commit();
        } catch (Exception e) {
            if (tr != null) tr.rollback();
            e.printStackTrace();
        }

        return isDeleted;
    }
}
