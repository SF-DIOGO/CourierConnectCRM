package com.courierconnect.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/courierconnection";
    private static final String USER = "root";
    private static final String PASSWORD = "SAbr513042#";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("ERROR: Could not connect to database.");
            e.printStackTrace();
            return null;
        }
    }
}
