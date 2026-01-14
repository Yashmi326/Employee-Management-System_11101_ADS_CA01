package com.example.employee_management.Service;

import com.example.employee_management.DTO.EmployeeRequest;
import com.example.employee_management.entity.Department;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.Repository.EmployeeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @PersistenceContext
    private EntityManager entityManager;

    // --- FIX: Using EntityManager to call the Procedure manually ---
    @Transactional
    @SuppressWarnings("unchecked")
    public List<Employee> getAllEmployees() {
        // This strictly uses the Stored Procedure "GetAllEmployees"
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("GetAllEmployees", Employee.class);
        return query.getResultList();
    }

    // --- FIX: Using EntityManager for GetByID as well to be safe ---
    @Transactional
    public Employee getEmployeeById(int id) {
        // This strictly uses the Stored Procedure "GetEmployeesByID"
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("GetEmployeesByID", Employee.class);
        query.registerStoredProcedureParameter("p_emp_id", Integer.class, ParameterMode.IN);
        query.setParameter("p_emp_id", id);
        return (Employee) query.getSingleResult();
    }

    // Count employees by department (Already Working)
    public int countEmployeesByDepartment(int deptId) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("CountEmployeesByDept");
        query.registerStoredProcedureParameter("p_dept_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_total_count", Integer.class, ParameterMode.OUT);
        query.setParameter("p_dept_id", deptId);
        query.execute();
        return (Integer) query.getOutputParameterValue("p_total_count");
    }

    // Add Employee (With Manual ID Generation)
    @Transactional
    public String addEmployee(EmployeeRequest request) {
        if (request == null || request.getDeptId() == null) {
            throw new IllegalArgumentException("deptId is required");
        }

        Integer maxId = employeeRepository.findMaxId();
        int nextId = (maxId == null) ? 1 : maxId + 1;

        Department dept = Department.builder()
                .deptId(request.getDeptId())
                .build();

        Employee emp = Employee.builder()
                .empId(nextId)
                .empName(request.getEmpName())
                .department(dept)
                .salary(request.getSalary())
                .email(request.getEmail())
                .city(request.getCity())
                .build();

        employeeRepository.save(emp);
        return "Employee added successfully";
    }

    @Transactional
    public Employee updateEmployee(int id, EmployeeRequest request) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (request != null) {
            if (request.getEmpName() != null) existing.setEmpName(request.getEmpName());
            if (request.getSalary() != null) existing.setSalary(request.getSalary());
            if (request.getEmail() != null) existing.setEmail(request.getEmail());
            if (request.getCity() != null) existing.setCity(request.getCity());
            if (request.getDeptId() != null) {
                Department dept = Department.builder().deptId(request.getDeptId()).build();
                existing.setDepartment(dept);
            }
        }
        return employeeRepository.save(existing);
    }

    @Transactional
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }
}