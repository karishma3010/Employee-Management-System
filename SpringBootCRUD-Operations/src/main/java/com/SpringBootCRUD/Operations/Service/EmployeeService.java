package com.SpringBootCRUD.Operations.Service;

import com.SpringBootCRUD.Operations.Entity.Employee;
import com.SpringBootCRUD.Operations.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    //get All Employee list
    public List<Employee> getEmployee(){
        return repo.findAll();
    }

    //save employee
    public Employee saveEmployee(Employee employee){
        return repo.save(employee);
    }

    //get Employee using id
    public Employee getEmployeeById(Long id){
        return repo.findById(id).orElse(null);
    }

    //delete Employee
    public void deleteEmployee(Long id){
        repo.deleteById(id);
    }


}
