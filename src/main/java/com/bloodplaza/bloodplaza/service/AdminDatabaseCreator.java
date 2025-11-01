package com.bloodplaza.bloodplaza.service;

import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@Component
public class AdminDatabaseCreator {

    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/";
    private static final String MYSQL_USER = "root";
    private static final String MYSQL_PASSWORD = "root123";

    public void createDatabaseForAdmin(String adminUsername) {
        String dbName = adminUsername.toLowerCase().replaceAll("[^a-zA-Z0-9]", "_");
        try (Connection connection = DriverManager.getConnection(MYSQL_URL, MYSQL_USER, MYSQL_PASSWORD);
             Statement stmt = connection.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + dbName);

            try (Connection adminConn = DriverManager.getConnection(MYSQL_URL + dbName, MYSQL_USER, MYSQL_PASSWORD);
                 Statement s = adminConn.createStatement()) {

                s.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS donors (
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
                    );
                """);

                s.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS hospitals (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        username VARCHAR(255),
                        password VARCHAR(255),
                        name VARCHAR(255),
                        uniqnumb VARCHAR(255),
                        phone VARCHAR(20),
                        email VARCHAR(255),
                        htype VARCHAR(100),
                        state VARCHAR(255),
                        district VARCHAR(255),
                        mandal VARCHAR(255),
                        registrationdate DATETIME
                    );
                """);

                s.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS hospital_donor (
                        count INT AUTO_INCREMENT PRIMARY KEY,
                        hid INT,
                        hname VARCHAR(255),
                        did INT,
                        dname VARCHAR(255),
                        hstate VARCHAR(255),
                        hdistrict VARCHAR(255),
                        hmandal VARCHAR(255),
                        dateofdone DATETIME
                    );
                """);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
