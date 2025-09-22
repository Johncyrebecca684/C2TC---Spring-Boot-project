package com.tnsif.placementsystem.repository;

import com.tnsif.placementsystem.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
    // Optional: Add findByUsername or login-based queries later
}
