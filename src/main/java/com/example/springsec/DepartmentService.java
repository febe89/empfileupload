package com.example.springsec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // CREATE
    public Department create(Department department) {
        return departmentRepository.save(department);
    }

    // GET ALL
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    // GET BY ID
    public Department getById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    // UPDATE
    public Department update(Long id, Department department) {
        Department existing = getById(id);
        existing.setName(department.getName());
        return departmentRepository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }
}