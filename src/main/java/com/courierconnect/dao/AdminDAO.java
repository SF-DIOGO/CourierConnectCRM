package com.courierconnect.dao;

import com.courierconnect.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // Validate login credentials
    public boolean validateLogin(String username, String password) {
        String sql = "SELECT * FROM admin_user WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // login válido se encontrou linha
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Create a new admin user
    public boolean createAdmin(String username, String password) {
        String sql = "INSERT INTO admin_user (username, password) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            int rows = stmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            // erro comum: username duplicado
            e.printStackTrace();
        }

        return false;
    }

    // Check if username already exists
    public boolean usernameExists(String username) {
        String sql = "SELECT username FROM admin_user WHERE username = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}