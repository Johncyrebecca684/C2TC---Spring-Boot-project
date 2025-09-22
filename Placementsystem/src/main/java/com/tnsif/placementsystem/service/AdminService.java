package com.tnsif.placementsystem.service;

import com.tnsif.placementsystem.model.Admin;

import java.util.List;

public interface AdminService {
    Admin addAdmin(Admin admin);
    List<Admin> getAllAdmins();
    Admin getAdminById(Long id);
    Admin updateAdmin(Long id, Admin updatedAdmin);
    void deleteAdmin(Long id);
}
