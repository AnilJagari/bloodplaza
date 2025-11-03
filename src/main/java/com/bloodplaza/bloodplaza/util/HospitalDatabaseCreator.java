package com.bloodplaza.bloodplaza.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class HospitalDatabaseCreator {

    private static final String MYSQL_URL = "jdbc:mysql://localhost:3306/";
    private static final String USER = "root";
    private static final String PASSWORD = "root123";

    public static void createHospitalDB(String dbName) {
        try (Connection conn = DriverManager.getConnection(MYSQL_URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS `" + dbName + "`");

            try (Connection newConn = DriverManager.getConnection(MYSQL_URL + dbName, USER, PASSWORD);
                 Statement newStmt = newConn.createStatement()) {

                newStmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS donor_info (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(255),
                        bloodgroup VARCHAR(50),
                        contact VARCHAR(100),
                        last_donation DATE
                    )
                """);

                newStmt.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS blood_units (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        bloodgroup VARCHAR(10),
                        quantity INT
                    )
                """);
            }

            System.out.println("✅ Database and tables created for hospital: " + dbName);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error creating DB for hospital: " + dbName, e);
        }
    }
}
