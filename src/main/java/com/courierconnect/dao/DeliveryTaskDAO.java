package com.courierconnect.dao;

import com.courierconnect.model.DeliveryTask;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryTaskDAO {

    public void create(DeliveryTask task) {
        String sql = "INSERT INTO delivery_task (description, pickup_location, dropoff_location, client_id, courier_id, status) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, task.getDescription());
            stmt.setString(2, task.getPickupLocation());
            stmt.setString(3, task.getDropoffLocation());
            stmt.setInt(4, task.getClientId());
            stmt.setInt(5, task.getCourierId());
            stmt.setString(6, task.getStatus());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<DeliveryTask> findByClientId(int clientId) {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task WHERE client_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DeliveryTask t = new DeliveryTask();
                t.setTaskId(rs.getInt("task_id"));
                t.setDescription(rs.getString("description"));
                t.setPickupLocation(rs.getString("pickup_location"));
                t.setDropoffLocation(rs.getString("dropoff_location"));
                t.setClientId(rs.getInt("client_id"));
                t.setCourierId(rs.getInt("courier_id"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<DeliveryTask> findByCourierId(int courierId) {
        List<DeliveryTask> list = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DeliveryTask t = new DeliveryTask();
                t.setTaskId(rs.getInt("task_id"));
                t.setDescription(rs.getString("description"));
                t.setPickupLocation(rs.getString("pickup_location"));
                t.setDropoffLocation(rs.getString("dropoff_location"));
                t.setClientId(rs.getInt("client_id"));
                t.setCourierId(rs.getInt("courier_id"));
                t.setStatus(rs.getString("status"));
                list.add(t);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updateStatus(int taskId, String newStatus) {
        String sql = "UPDATE delivery_task SET status = ? WHERE task_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newStatus);
            stmt.setInt(2, taskId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}