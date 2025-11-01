package com.bloodplaza.bloodplaza.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class AdminDatabaseCreator {

    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    public static void createDatabaseForAdmin(String dbName) {
        try (Connection conn = DriverManager.getConnection(MYSQL_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            // Create database
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName + "`");

            // Connect to new DB
            try (Connection newConn = DriverManager.getConnection(MYSQL_URL + dbName, USER, PASSWORD);
                 Statement newStmt = newConn.createStatement()) {

                // Create donor table
                newStmt.executeUpdate("""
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
                    );
                """);

                // Create hospital table
                newStmt.executeUpdate("""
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
                    );
                """);

                // Create hospital_donar table
                newStmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS hospital_donar (
                        count INT AUTO_INCREMENT PRIMARY KEY,
                        hid INT,
                        hname VARCHAR(225),
                        did INT,
                        dname VARCHAR(225),
                        hstate VARCHAR(255),
                        hdistrict VARCHAR(255),
                        hmandal VARCHAR(255),
                        dateofdone DATETIME
                    );
                """);
            }

            System.out.println("✅ Database and tables created successfully for admin: " + dbName);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error creating database for admin: " + dbName, e);
        }
    }

}
