package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.Admin;
import com.bloodplaza.bloodplaza.model.State;
import com.bloodplaza.bloodplaza.model.District;
import com.bloodplaza.bloodplaza.model.Mandal;
import com.bloodplaza.bloodplaza.repository.AdminRepository;
import com.bloodplaza.bloodplaza.repository.StateRepository;
import com.bloodplaza.bloodplaza.repository.DistrictRepository;
import com.bloodplaza.bloodplaza.repository.MandalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private StateRepository stateRepository;

    @Autowired
    private DistrictRepository districtRepository;

    @Autowired
    private MandalRepository mandalRepository;

    @Override
    public Admin saveAdmin(Admin admin) {

        if (admin.getState() != null && admin.getState().getId() != null) {
            admin.setState(stateRepository.findById(admin.getState().getId()).orElse(null));
        }
        if (admin.getDistrict() != null && admin.getDistrict().getId() != null) {
            admin.setDistrict(districtRepository.findById(admin.getDistrict().getId()).orElse(null));
        }
        if (admin.getMandal() != null && admin.getMandal().getId() != null) {
            admin.setMandal(mandalRepository.findById(admin.getMandal().getId()).orElse(null));
        }

        // ✅ Create DB name
        String dbName = admin.getName().trim().replaceAll("\\s+", "_").toLowerCase();
        admin.setDbName(dbName);

        // ✅ Save admin first in bloodplaza DB
        Admin savedAdmin = adminRepository.save(admin);

        // ✅ Then create their DB and tables
        createAdminDatabase(dbName);
        createAdminTables(dbName);

        return savedAdmin;
    }

    @Override
    public Optional<Admin> validateLogin(String username, String password) {
        Optional<Admin> adminOpt = adminRepository.findByUsername(username);
        if (adminOpt.isPresent() && adminOpt.get().getPassword().equals(password)) {
            return adminOpt;
        }
        return Optional.empty();
    }

    private void createAdminDatabase(String dbName) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "root123");
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName + "`");
            System.out.println("✅ Database created: " + dbName);
        } catch (SQLException e) {
            System.err.println("❌ Failed to create DB " + dbName + ": " + e.getMessage());
        }
    }

    private void createAdminTables(String dbName) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + dbName, "root", "root123");
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS donor (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(255),
                    password VARCHAR(255),
                    fullname VARCHAR(255),
                    phone VARCHAR(100),
                    email VARCHAR(255),
                    gender VARCHAR(50),
                    bloodgroup VARCHAR(100),
                    aadhaar VARCHAR(20),
                    dateofbirth DATE,
                    category VARCHAR(10),
                    state VARCHAR(255),
                    district VARCHAR(255),
                    mandal VARCHAR(255),
                    registerdate DATETIME,
                    lastdonationdate DATETIME
                )
                """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS hospital (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(200),
                    password VARCHAR(200),
                    name VARCHAR(200),
                    uniqnumb VARCHAR(200),
                    phone VARCHAR(20),
                    email VARCHAR(255),
                    htype VARCHAR(100),
                    state VARCHAR(255),
                    district VARCHAR(255),
                    mandal VARCHAR(255),
                    registrationdate DATETIME
                )
                """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS hospital_donor (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    hid INT,
                    hname VARCHAR(225),
                    did INT,
                    dname VARCHAR(225),
                    hstate VARCHAR(255),
                    hdistrict VARCHAR(255),
                    hmandal VARCHAR(255),
                    dateofdone DATETIME
                )
                """);

            System.out.println("✅ Tables created in " + dbName);

        } catch (SQLException e) {
            System.err.println("❌ Failed to create tables in " + dbName + ": " + e.getMessage());
        }
    }
}
