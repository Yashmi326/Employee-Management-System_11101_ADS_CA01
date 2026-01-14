package com.example.employee_management.Repository;

import com.example.employee_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // Matches SQL Screenshot: CREATE PROCEDURE GetAllEmployees()
    @Procedure(procedureName = "GetAllEmployees")
    List<Employee> getAllEmployeesViaProcedure();

    // Matches SQL Screenshot: CREATE PROCEDURE GetEmployeesByID(IN p_emp_id INT)
    @Procedure(procedureName = "GetEmployeesByID")
    Employee getEmployeeByEmpIdViaProcedure(@Param("p_emp_id") int id);

    @Query("SELECT MAX(e.empId) FROM Employee e")
    Integer findMaxId();
}