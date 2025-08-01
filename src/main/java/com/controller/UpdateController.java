package com.controller;

import com.entities.Employee;
import com.service.UpdateService;

public class UpdateController {
    public static void main(String[] args) {
        UpdateService service = new UpdateService();

        Employee emp = new Employee();
        emp.setEmp_id(3);
        emp.setAge(26);
        emp.setDepartment("HR");
        emp.setName("Swara");
        
        

        boolean result = service.updateEmployee(emp);
        if (result) {
            System.out.println("Employee updated successfully.");
        } else {
            System.out.println("Employee update failed.");
        }
    }
}
