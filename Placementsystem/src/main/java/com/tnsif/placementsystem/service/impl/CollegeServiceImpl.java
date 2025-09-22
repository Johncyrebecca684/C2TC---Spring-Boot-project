package com.tnsif.placementsystem.service.impl;

import com.tnsif.placementsystem.model.College;
import com.tnsif.placementsystem.repository.CollegeRepository;
import com.tnsif.placementsystem.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeRepository collegeRepository;

    @Override
    public College addCollege(College college) {
        return collegeRepository.save(college);
    }

    @Override
    public List<College> getAllColleges() {
        return collegeRepository.findAll();
    }

    @Override
    public College getCollegeById(Long id) {
        return collegeRepository.findById(id).orElse(null);
    }

    @Override
    public College updateCollege(Long id, College updatedCollege) {
        College college = getCollegeById(id);
        if (college == null) return null;

        college.setName(updatedCollege.getName());
        college.setLocation(updatedCollege.getLocation());
        college.setCode(updatedCollege.getCode());
        college.setEmail(updatedCollege.getEmail());
        college.setPhone(updatedCollege.getPhone());
        college.setWebsite(updatedCollege.getWebsite());
        college.setPrincipal(updatedCollege.getPrincipal());
        college.setUniversity(updatedCollege.getUniversity());
        college.setType(updatedCollege.getType());

        return collegeRepository.save(college);
    }

    @Override
    public void deleteCollege(Long id) {
        collegeRepository.deleteById(id);
    }
}
