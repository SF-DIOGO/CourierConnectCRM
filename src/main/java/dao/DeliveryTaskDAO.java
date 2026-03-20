package dao;

import model.DeliveryTask;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryTaskDAO {

    // CREATE
    public void addTask(DeliveryTask task) {
        String sql = "INSERT INTO delivery_task (pickup_location, dropoff_location, status, creation_date, completion_date, client_id, courier_id) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, task.getPickupLocation());
            stmt.setString(2, task.getDropoffLocation());
            stmt.setString(3, task.getStatus());
            stmt.setTimestamp(4, Timestamp.valueOf(task.getCreationDate()));

            if (task.getCompletionDate() != null) {
                stmt.setTimestamp(5, Timestamp.valueOf(task.getCompletionDate()));
            } else {
                stmt.setNull(5, Types.TIMESTAMP);
            }

            stmt.setInt(6, task.getClientId());
            stmt.setInt(7, task.getCourierId());

            stmt.executeUpdate();
            System.out.println("Task added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<DeliveryTask> getAllTasks() {
        List<DeliveryTask> tasks = new ArrayList<>();
        String sql = "SELECT * FROM delivery_task";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                DeliveryTask task = new DeliveryTask();

                task.setTaskId(rs.getInt("task_id"));
                task.setPickupLocation(rs.getString("pickup_location"));
                task.setDropoffLocation(rs.getString("dropoff_location"));
                task.setStatus(rs.getString("status"));
                task.setCreationDate(rs.getTimestamp("creation_date").toLocalDateTime());

                Timestamp completion = rs.getTimestamp("completion_date");
                task.setCompletionDate(completion != null ? completion.toLocalDateTime() : null);

                task.setClientId(rs.getInt("client_id"));
                task.setCourierId(rs.getInt("courier_id"));

                tasks.add(task);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return tasks;
    }
}