package com.courierconnect.dao;

import com.courierconnect.model.Courier;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourierDAO {

    public void create(Courier courier) {
        String sql = "INSERT INTO courier (name, vehicle_type, available, daily_rate, phone, email, password) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getVehicleType());
            stmt.setBoolean(3, courier.isAvailable());
            stmt.setDouble(4, courier.getDailyRate());
            stmt.setString(5, courier.getPhone());
            stmt.setString(6, courier.getEmail());
            stmt.setString(7, courier.getPassword());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Courier findByEmail(String email) {
        String sql = "SELECT * FROM courier WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Courier c = new Courier();
                c.setCourierId(rs.getInt("courier_id"));
                c.setName(rs.getString("name"));
                c.setVehicleType(rs.getString("vehicle_type"));
                c.setAvailable(rs.getBoolean("available"));
                c.setDailyRate(rs.getDouble("daily_rate"));
                c.setPhone(rs.getString("phone"));
                c.setEmail(rs.getString("email"));
                c.setPassword(rs.getString("password"));
                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public Courier findById(int id) {
        String sql = "SELECT * FROM courier WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Courier c = new Courier();
                c.setCourierId(rs.getInt("courier_id"));
                c.setName(rs.getString("name"));
                c.setVehicleType(rs.getString("vehicle_type"));
                c.setAvailable(rs.getBoolean("available"));
                c.setDailyRate(rs.getDouble("daily_rate"));
                c.setPhone(rs.getString("phone"));
                c.setEmail(rs.getString("email"));
                c.setPassword(rs.getString("password"));
                return c;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Courier> findAll() {
        List<Courier> list = new ArrayList<>();
        String sql = "SELECT * FROM courier";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Courier c = new Courier();
                c.setCourierId(rs.getInt("courier_id"));
                c.setName(rs.getString("name"));
                c.setVehicleType(rs.getString("vehicle_type"));
                c.setAvailable(rs.getBoolean("available"));
                c.setDailyRate(rs.getDouble("daily_rate"));
                c.setPhone(rs.getString("phone"));
                c.setEmail(rs.getString("email"));
                c.setPassword(rs.getString("password"));
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}