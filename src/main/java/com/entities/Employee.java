package com.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

public class Employee {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_id;
    private int age;
    
    private String department;
    private String name;
   
    public Employee() {
    }

    public Employee(int emp_id, int age,  String department,String name) {
        super();
        this.emp_id = emp_id;
        this.age = age;
       
        this.department = department;
        this.name = name;
    }

    public int getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

   

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
  
 
    @Override
    public String toString() {
    	return "Employee [emp_id=" + emp_id + ", age=" + age + ", department=" + department +  ",name=" + name + "]";

    }
}



