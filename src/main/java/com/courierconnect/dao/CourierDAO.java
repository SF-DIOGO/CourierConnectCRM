package com.courierconnect.dao;

import com.courierconnect.model.Courier;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourierDAO {

    public Courier findByEmail(String email) {

        String sql = "SELECT * FROM courier WHERE email = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Courier(
                        rs.getInt("courier_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("vehicle_type"),
                        rs.getInt("available"),
                        rs.getDouble("daily_rate"),
                        rs.getInt("days_worked")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public int create(Courier courier) {

        String sql = "INSERT INTO courier (name, vehicle_type, available, daily_rate) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getVehicleType());
            stmt.setInt(3, courier.getAvailable());
            stmt.setDouble(4, courier.getDailyRate());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
    public Courier findById(int courierId) {

        String sql = "SELECT * FROM courier WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Courier(
                        rs.getInt("courier_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("vehicle_type"),
                        rs.getInt("available"),
                        rs.getDouble("daily_rate"),
                        rs.getInt("days_worked")
                );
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
                Courier c = new Courier(
                        rs.getInt("courier_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("vehicle_type"),
                        rs.getInt("available"),
                        rs.getDouble("daily_rate"),
                        rs.getInt("days_worked")
                );
                list.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateAvailability(int courierId, int available) {

        String sql = "UPDATE courier SET available = ? WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, available);
            stmt.setInt(2, courierId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void incrementWorkDay(int courierId) {

        String sql = "UPDATE courier SET days_worked = days_worked + 1 WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}