package com.SpringBootCRUD.Operations.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Employee_Table")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Employee_Name")
    private  String name;

    @Column(name = "Department")
    private String department;

    @Column(name = "Employee_Email")
    private  String email;

    @Column(name = "Salary")
    private  float salary;


    public Employee() {
    }

    public Employee( String name, String department,String email, float salary) {
        this.name = name;
        this.department=department;
        this.email = email;
        this.salary = salary;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment(){
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
}
