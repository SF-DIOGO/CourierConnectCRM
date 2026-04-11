package com.courierconnect.dao;

import com.courierconnect.model.DeliveryTask;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryTaskDAO {

    public void create(DeliveryTask t) {
        String sql = "INSERT INTO delivery_task (client_id, courier_id, pickup_location, dropoff_location, description, status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, t.getClientId());

            if (t.getCourierId() != null) stmt.setInt(2, t.getCourierId());
            else stmt.setNull(2, Types.INTEGER);

            stmt.setString(3, t.getPickupLocation());
            stmt.setString(4, t.getDropoffLocation());
            stmt.setString(5, t.getDescription());
            stmt.setString(6, t.getStatus());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                t.setTaskId(rs.getInt(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public DeliveryTask findById(int taskId) {
        String sql = "SELECT * FROM delivery_task WHERE task_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, taskId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) return mapRow(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<DeliveryTask> findAll() {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task ORDER BY task_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DeliveryTask> findPending() {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task WHERE status = 'Pending' ORDER BY task_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DeliveryTask> findByClientId(int clientId) {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task WHERE client_id = ? ORDER BY task_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DeliveryTask> findByCourierId(int courierId) {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task WHERE courier_id = ? ORDER BY task_id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) list.add(mapRow(rs));

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateStatus(int taskId, String status) {
        String sql = "UPDATE delivery_task SET status = ? WHERE task_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, taskId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void assignCourier(int taskId, int courierId) {
        String sql = "UPDATE delivery_task SET courier_id = ?, status = 'Assigned' WHERE task_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            stmt.setInt(2, taskId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private DeliveryTask mapRow(ResultSet rs) throws SQLException {
        DeliveryTask t = new DeliveryTask();
        t.setTaskId(rs.getInt("task_id"));
        t.setClientId(rs.getInt("client_id"));

        int courierId = rs.getInt("courier_id");
        if (!rs.wasNull()) t.setCourierId(courierId);
        else t.setCourierId(null);

        t.setPickupLocation(rs.getString("pickup_location"));
        t.setDropoffLocation(rs.getString("dropoff_location"));
        t.setDescription(rs.getString("description"));
        t.setStatus(rs.getString("status"));

        return t;
    }
}