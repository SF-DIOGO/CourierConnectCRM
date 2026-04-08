package com.courierconnect.dao;

import com.courierconnect.model.Admin;
import com.courierconnect.util.DBConnection;

import java.sql.*;

public class AdminControllerDAO {

    public Admin findByUsername(String username) {
        String sql = "SELECT * FROM admin WHERE username = ?";
        Admin admin = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                admin = new Admin();
                admin.setAdminId(rs.getInt("admin_id"));
                admin.setUsername(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return admin;
    }
}