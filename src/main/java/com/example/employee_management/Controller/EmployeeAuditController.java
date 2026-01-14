package com.example.employee_management.Controller;

import com.example.employee_management.entity.EmployeeAudit; // Ensure this entity exists
import com.example.employee_management.Service.EmployeeAuditService; // Create this service
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class EmployeeAuditController {

    private final EmployeeAuditService auditService;

    // GET all audit logs to verify triggers [cite: 27, 46]
    @GetMapping("/logs")
    public ResponseEntity<List<EmployeeAudit>> getAllAuditLogs() {
        return ResponseEntity.ok(auditService.getAllAudits());
    }
}