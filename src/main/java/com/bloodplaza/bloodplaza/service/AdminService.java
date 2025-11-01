package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Admin;
import java.util.Optional;

public interface AdminService {
    Admin saveAdmin(Admin admin);
    Optional<Admin> validateLogin(String username, String password);
}
