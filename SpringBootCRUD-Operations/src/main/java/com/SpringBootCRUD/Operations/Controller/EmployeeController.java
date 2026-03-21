package com.SpringBootCRUD.Operations.Controller;

import com.SpringBootCRUD.Operations.Entity.Employee;
import com.SpringBootCRUD.Operations.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @GetMapping("/employee")
    public List<Employee> getAllEmployee(){
        return service.getEmployee();
    }


    @GetMapping("/employee/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return service.getEmployeeById(id);
    }

    @PostMapping("/employee/add")
    //@ResponseStatus(code = HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody Employee employee){
        return service.saveEmployee(employee);

    }

    @DeleteMapping("/employee/delete/{id}")
    public void deleteEmployee(@PathVariable Long id){
        service.deleteEmployee(id);

    }
}
