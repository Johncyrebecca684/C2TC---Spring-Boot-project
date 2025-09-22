package com.tnsif.placementsystem.repository;

import com.tnsif.placementsystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // You can add custom queries later if needed
}