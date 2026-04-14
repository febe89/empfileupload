package com.example.springsec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // ✅ CREATE Department
    @PostMapping
    public Department create(@RequestBody Department department) {
        return departmentService.create(department);
    }

    // ✅ GET ALL Departments
    @GetMapping
    public List<Department> getAll() {
        return departmentService.getAll();
    }

    // ✅ GET by ID
    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return departmentService.getById(id);
    }

    // ✅ UPDATE Department
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department department) {
        return departmentService.update(id, department);
    }

    // ✅ DELETE Department
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        departmentService.delete(id);
    }
}
