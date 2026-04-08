package com.courierconnect.dao;

import com.courierconnect.model.Payment;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    // CREATE
    public void create(Payment p) {
        String sql = "INSERT INTO payment (week_start, week_end, days_worked, amount, client_id, courier_id, task_id, payment_type, payment_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setDate(1, p.getWeekStart() != null ? Date.valueOf(p.getWeekStart()) : null);
            stmt.setDate(2, p.getWeekEnd() != null ? Date.valueOf(p.getWeekEnd()) : null);
            stmt.setInt(3, p.getDaysWorked());
            stmt.setDouble(4, p.getAmount());
            if (p.getClientId() > 0) stmt.setInt(5, p.getClientId()); else stmt.setNull(5, Types.INTEGER);
            if (p.getCourierId() > 0) stmt.setInt(6, p.getCourierId()); else stmt.setNull(6, Types.INTEGER);
            if (p.getTaskId() > 0) stmt.setInt(7, p.getTaskId()); else stmt.setNull(7, Types.INTEGER);
            stmt.setString(8, p.getPaymentType());
            stmt.setDate(9, p.getPaymentDate() != null ? Date.valueOf(p.getPaymentDate()) : null);

            int affected = stmt.executeUpdate();
            if (affected == 0) {
                throw new SQLException("Creating payment failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    p.setPaymentId(generatedKeys.getInt(1));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ by id
    public Payment findById(int paymentId) {
        String sql = "SELECT * FROM payment WHERE payment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, paymentId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) return mapRowToPayment(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // READ all
    public List<Payment> findAll() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payment ORDER BY payment_date DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowToPayment(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public void update(Payment p) {
        String sql = "UPDATE payment SET week_start = ?, week_end = ?, days_worked = ?, amount = ?, client_id = ?, courier_id = ?, task_id = ?, payment_type = ?, payment_date = ? WHERE payment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDate(1, p.getWeekStart() != null ? Date.valueOf(p.getWeekStart()) : null);
            stmt.setDate(2, p.getWeekEnd() != null ? Date.valueOf(p.getWeekEnd()) : null);
            stmt.setInt(3, p.getDaysWorked());
            stmt.setDouble(4, p.getAmount());
            if (p.getClientId() > 0) stmt.setInt(5, p.getClientId()); else stmt.setNull(5, Types.INTEGER);
            if (p.getCourierId() > 0) stmt.setInt(6, p.getCourierId()); else stmt.setNull(6, Types.INTEGER);
            if (p.getTaskId() > 0) stmt.setInt(7, p.getTaskId()); else stmt.setNull(7, Types.INTEGER);
            stmt.setString(8, p.getPaymentType());
            stmt.setDate(9, p.getPaymentDate() != null ? Date.valueOf(p.getPaymentDate()) : null);
            stmt.setInt(10, p.getPaymentId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int paymentId) {
        String sql = "DELETE FROM payment WHERE payment_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, paymentId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Helper to map ResultSet row to Payment
    private Payment mapRowToPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setPaymentId(rs.getInt("payment_id"));

        Date ws = rs.getDate("week_start");
        if (ws != null) p.setWeekStart(ws.toLocalDate());

        Date we = rs.getDate("week_end");
        if (we != null) p.setWeekEnd(we.toLocalDate());

        p.setDaysWorked(rs.getInt("days_worked"));
        p.setAmount(rs.getDouble("amount"));
        p.setClientId(rs.getInt("client_id"));
        p.setCourierId(rs.getInt("courier_id"));
        p.setTaskId(rs.getInt("task_id"));
        p.setPaymentType(rs.getString("payment_type"));

        Date pd = rs.getDate("payment_date");
        if (pd != null) p.setPaymentDate(pd.toLocalDate());

        return p;
    }
}