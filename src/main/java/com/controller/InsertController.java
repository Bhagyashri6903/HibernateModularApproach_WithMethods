package com.controller;

import com.entities.Employee;
import com.service.InsertService;


public class InsertController {
    public static void main(String[] args) {
        InsertService service = new InsertService();

        Employee emp = new Employee();
        emp.setAge(25);
        emp.setDepartment("IT");
        emp.setName("Shraddha");

        service.insertEmployee(emp);
        System.out.println("Employee inserted successfully.");
    }
}
