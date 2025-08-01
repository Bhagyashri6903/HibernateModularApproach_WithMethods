package com.service;

import com.dao.InsertDao;
import com.entities.Employee;

public class InsertService {

    private InsertDao dao;

    public InsertService() {
        dao = new InsertDao();
    }

    public void insertEmployee(Employee emp) {
        dao.insertEmployee(emp);
    }
}
