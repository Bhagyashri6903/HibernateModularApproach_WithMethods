package com.service;

import com.dao.DeleteDao;

public class DeleteService {

    private DeleteDao dao;

    public DeleteService() {
        dao = new DeleteDao();
    }

    public boolean deleteEmployeeById(int empId) {
        return dao.deleteEmployeeById(empId);
    }
}
