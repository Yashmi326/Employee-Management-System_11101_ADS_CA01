package com.example.employee_management.Repository;

import com.example.employee_management.entity.EmployeeAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeAuditRepository extends JpaRepository<EmployeeAudit, Integer> {

    // Custom query to find audit logs for a specific employee
    List<EmployeeAudit> findByEmpId(int empId);
}