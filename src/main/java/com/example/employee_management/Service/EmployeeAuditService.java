package com.example.employee_management.Service;

import com.example.employee_management.entity.EmployeeAudit;
import com.example.employee_management.Repository.EmployeeAuditRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeAuditService {

    private final EmployeeAuditRepository auditRepository;

    // GET all audits to verify triggers fired [cite: 35, 46]
    public List<EmployeeAudit> getAllAudits() {
        return auditRepository.findAll();
    }

    // GET audit by ID
    public EmployeeAudit getAuditById(int id) {
        return auditRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Audit record not found"));
    }

    // GET audits by employee ID to track specific history
    public List<EmployeeAudit> getAuditsByEmployeeId(int empId) {
        return auditRepository.findByEmpId(empId);
    }
}