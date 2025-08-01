package com.service;

import com.dao.UpdateDao;
import com.entities.Employee;

public class UpdateService {

    private UpdateDao dao;

    public UpdateService() {
        dao = new UpdateDao();
    }

    public boolean updateEmployee(Employee emp) {
        return dao.updateEmployee(emp);
    }
}
