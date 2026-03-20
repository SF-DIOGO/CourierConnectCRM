package dao;

import model.Courier;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourierDAO {

    // CREATE
    public void addCourier(Courier courier) {
        String sql = "INSERT INTO courier (name, vehicle_type, available, daily_rate) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getVehicleType());
            stmt.setBoolean(3, courier.isAvailable());
            stmt.setDouble(4, courier.getDailyRate());

            stmt.executeUpdate();
            System.out.println("Courier added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ (by ID)
    public Courier getCourierById(int id) {
        String sql = "SELECT * FROM courier WHERE courier_id = ?";
        Courier courier = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                courier = new Courier(
                        rs.getInt("courier_id"),
                        rs.getString("name"),
                        rs.getString("vehicle_type"),
                        rs.getBoolean("available"),
                        rs.getDouble("daily_rate")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return courier;
    }

    // READ ALL
    public List<Courier> getAllCouriers() {
        List<Courier> couriers = new ArrayList<>();
        String sql = "SELECT * FROM courier";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Courier courier = new Courier(
                        rs.getInt("courier_id"),
                        rs.getString("name"),
                        rs.getString("vehicle_type"),
                        rs.getBoolean("available"),
                        rs.getDouble("daily_rate")
                );
                couriers.add(courier);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return couriers;
    }

    // UPDATE
    public void updateCourier(Courier courier) {
        String sql = "UPDATE courier SET name = ?, vehicle_type = ?, available = ?, daily_rate = ? WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courier.getName());
            stmt.setString(2, courier.getVehicleType());
            stmt.setBoolean(3, courier.isAvailable());
            stmt.setDouble(4, courier.getDailyRate());
            stmt.setInt(5, courier.getCourierId());

            stmt.executeUpdate();
            System.out.println("Courier updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteCourier(int id) {
        String sql = "DELETE FROM courier WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Courier deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}