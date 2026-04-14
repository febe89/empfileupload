package com.example.springsec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service


public class EmployeeService {

    @Autowired
    private FileStorageService fileStorageService;
    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;
    public Employee create(Employee employee) {

        // attach department properly
        if (employee.getDepartment() != null &&
                employee.getDepartment().getId() != null) {

            Department dept = departmentRepository.findById(
                    employee.getDepartment().getId()
            ).orElseThrow(() -> new RuntimeException("Department not found"));

            employee.setDepartment(dept);
        }

        return employeeRepository.save(employee);
    }

    public List<Employee> getAll() {
        return employeeRepository.findAll();
    }

    public Employee getById(Long id) {
        return employeeRepository.findById(id).orElseThrow();
    }
    public Employee update(Long id, Employee emp, MultipartFile file) {

        Employee existing = getById(id);

        existing.setName(emp.getName());
        existing.setEmail(emp.getEmail());
        existing.setSalary(emp.getSalary());
        existing.setJoiningDate(emp.getJoiningDate());
        existing.setRelieveDate(emp.getRelieveDate());

        if (emp.getDepartment() != null && emp.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(emp.getDepartment().getId())
                    .orElseThrow();
            existing.setDepartment(dept);
        }

        if (file != null && !file.isEmpty()) {
            String filePath = fileStorageService.saveFile(file);
            existing.setImageUrl(filePath);
        }

        return employeeRepository.save(existing);
    }

    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    public Employee uploadFile(Long id, MultipartFile file) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (file != null && !file.isEmpty()) {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

            try {
                Path path = Paths.get("uploads", fileName);
                Files.createDirectories(path.getParent());
                Files.copy(file.getInputStream(), path);

                employee.setImageUrl(path.toString());

            } catch (Exception e) {
                throw new RuntimeException("File upload failed");
            }
        }

        return employeeRepository.save(employee);
    }
}
