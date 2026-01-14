package com.example.employee_management.Service;

import com.example.employee_management.DTO.DepartmentRequest;
import com.example.employee_management.entity.Department;
import com.example.employee_management.Repository.DepartmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    // Handles logic for creating a new department [cite: 17, 34]
    @Transactional
    public Department addDepartment(DepartmentRequest request) {
        if (request == null || request.getDeptName() == null) {
            throw new IllegalArgumentException("deptName is required");
        }

        // Mapping DTO to Entity [cite: 17]
        Department department = Department.builder()
                .deptName(request.getDeptName())
                .build();
        return departmentRepository.save(department);
    }

    // Handles logic for updating department data [cite: 10]
    @Transactional
    public Department updateDepartment(int id, DepartmentRequest request) {
        if (request == null || request.getDeptName() == null) {
            throw new IllegalArgumentException("deptName is required");
        }
        Department existing = getDepartmentById(id);
        existing.setDeptName(request.getDeptName());
        return departmentRepository.save(existing);
    }

    // Supports the DELETE /department/:id operation [cite: 11]
    @Transactional
    public void deleteDepartment(int id) {
        departmentRepository.deleteById(id);
    }

    // Supports listing all departments [cite: 7, 17]
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // Supports retrieving a single department by ID [cite: 8]
    public Department getDepartmentById(int id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }
}