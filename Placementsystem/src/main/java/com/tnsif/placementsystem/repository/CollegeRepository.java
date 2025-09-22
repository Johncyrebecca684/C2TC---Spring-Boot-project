package com.tnsif.placementsystem.repository;

import com.tnsif.placementsystem.model.College;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollegeRepository extends JpaRepository<College, Long> {
    // Custom queries can go here later if needed
}
