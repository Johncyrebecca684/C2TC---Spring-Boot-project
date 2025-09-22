package com.tnsif.placementsystem.service;

import com.tnsif.placementsystem.model.College;

import java.util.List;

public interface CollegeService {
    College addCollege(College college);
    List<College> getAllColleges();
    College getCollegeById(Long id);
    College updateCollege(Long id, College updatedCollege);
    void deleteCollege(Long id);
}
