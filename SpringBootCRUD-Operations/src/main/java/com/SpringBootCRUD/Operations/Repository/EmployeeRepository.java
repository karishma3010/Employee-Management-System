package com.SpringBootCRUD.Operations.Repository;

import com.SpringBootCRUD.Operations.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
}
