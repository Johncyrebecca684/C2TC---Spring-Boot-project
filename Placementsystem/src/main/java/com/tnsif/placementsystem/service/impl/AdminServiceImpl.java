package com.tnsif.placementsystem.service.impl;

import com.tnsif.placementsystem.model.Admin;
import com.tnsif.placementsystem.repository.AdminRepository;
import com.tnsif.placementsystem.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Override
    public Admin addAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }

    @Override
    public Admin getAdminById(Long id) {
        return adminRepository.findById(id).orElse(null);
    }

    @Override
    public Admin updateAdmin(Long id, Admin updatedAdmin) {
        Admin admin = getAdminById(id);
        if (admin == null) return null;

        admin.setName(updatedAdmin.getName());
        admin.setEmail(updatedAdmin.getEmail());
        admin.setUsername(updatedAdmin.getUsername());
        admin.setPassword(updatedAdmin.getPassword());
        admin.setPhone(updatedAdmin.getPhone());
        admin.setRole(updatedAdmin.getRole());
        admin.setDepartment(updatedAdmin.getDepartment());
        admin.setAddress(updatedAdmin.getAddress());
        admin.setStatus(updatedAdmin.getStatus());

        return adminRepository.save(admin);
    }

    @Override
    public void deleteAdmin(Long id) {
        adminRepository.deleteById(id);
    }
}
