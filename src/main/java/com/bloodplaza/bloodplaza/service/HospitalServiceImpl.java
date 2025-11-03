package com.bloodplaza.bloodplaza.service;

import com.bloodplaza.bloodplaza.model.*;
import com.bloodplaza.bloodplaza.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

@Service
public class HospitalServiceImpl implements HospitalService {

    @Autowired
    private HospitalRepository hospitalRepo;

    @Autowired
    private StateRepository stateRepo;

    @Autowired
    private DistrictRepository districtRepo;

    @Autowired
    private MandalRepository mandalRepo;

    @Override
    public Hospital saveHospital(Hospital hospital) {
        if (hospital.getState() != null && hospital.getState().getId() != null)
            hospital.setState(stateRepo.findById(hospital.getState().getId()).orElse(null));
        if (hospital.getDistrict() != null && hospital.getDistrict().getId() != null)
            hospital.setDistrict(districtRepo.findById(hospital.getDistrict().getId()).orElse(null));
        if (hospital.getMandal() != null && hospital.getMandal().getId() != null)
            hospital.setMandal(mandalRepo.findById(hospital.getMandal().getId()).orElse(null));

        String dbName = hospital.getName().trim().replaceAll("\\s+", "_").toLowerCase();
        hospital.setDbName(dbName);

        Hospital saved = hospitalRepo.save(hospital);
        createHospitalDatabase(dbName);
        createHospitalTables(dbName);
        return saved;
    }

    @Override
    public Optional<Hospital> validateLogin(String username, String password) {
        Optional<Hospital> hospital = hospitalRepo.findByUsername(username);
        return hospital.filter(h -> h.getPassword().equals(password));
    }

    private void createHospitalDatabase(String dbName) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", "root", "root123");
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName + "`");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void createHospitalTables(String dbName) {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + dbName, "root", "root123");
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS donor_info (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    name VARCHAR(255),
                    bloodgroup VARCHAR(50),
                    contact VARCHAR(100),
                    last_donation DATE
                )
            """);
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS blood_units (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    bloodgroup VARCHAR(10),
                    quantity INT
                )
            """);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
