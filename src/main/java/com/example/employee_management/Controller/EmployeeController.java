package com.example.employee_management.Controller;

import com.example.employee_management.DTO.EmployeeRequest;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.Service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    // GET all employees via stored procedure [cite: 7, 29]
    @GetMapping("/get-all")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    // GET employee by ID via stored procedure [cite: 8, 30]
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    // COUNT employees by department via stored procedure [cite: 31]
    @GetMapping("/count-by-department/{deptId}")
    public ResponseEntity<Integer> countByDept(@PathVariable int deptId) {
        int count = employeeService.countEmployeesByDepartment(deptId);
        return ResponseEntity.ok(count);
    }

    // POST new employee via stored procedure [cite: 9, 32]
    @PostMapping("/add")
    public ResponseEntity<String> addEmployee(@RequestBody EmployeeRequest request) {
        try {
            String res = employeeService.addEmployee(request);
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT update employee [cite: 10]
    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody EmployeeRequest request) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, request));
    }

    // DELETE employee [cite: 11]
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }
}