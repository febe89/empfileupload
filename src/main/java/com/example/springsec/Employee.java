package com.example.springsec;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Double salary;

    private LocalDate joiningDate;
    private LocalDate relieveDate;

    private String imageUrl; // ✅ NEW FIELD

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}