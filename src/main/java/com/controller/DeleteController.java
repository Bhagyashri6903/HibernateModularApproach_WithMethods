package com.controller;

import com.service.DeleteService;

public class DeleteController {
    public static void main(String[] args) {
        DeleteService service = new DeleteService();

        int empId = 4;  
        boolean result = service.deleteEmployeeById(empId);

        if (result) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found or already deleted.");
        }
    }
}
