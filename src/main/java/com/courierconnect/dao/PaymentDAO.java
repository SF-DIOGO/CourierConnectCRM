package com.courierconnect.dao;

import com.courierconnect.model.Payment;
import com.courierconnect.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public int createAndReturnId(Payment payment) {

        String sql = "INSERT INTO payment (courier_id, client_id, task_id, payment_type, amount, days_worked, week_start, week_end, payment_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, payment.getCourierId());
            stmt.setInt(2, payment.getClientId());
            stmt.setInt(3, payment.getTaskId());
            stmt.setString(4, payment.getPaymentType());
            stmt.setDouble(5, payment.getAmount());
            stmt.setInt(6, payment.getDaysWorked());

            // week_start
            if (payment.getWeekStart() != null) {
                stmt.setDate(7, Date.valueOf(payment.getWeekStart()));
            } else {
                stmt.setNull(7, Types.DATE);
            }

            // week_end
            if (payment.getWeekEnd() != null) {
                stmt.setDate(8, Date.valueOf(payment.getWeekEnd()));
            } else {
                stmt.setNull(8, Types.DATE);
            }

            // payment_date (nunca deve ser null)
            stmt.setDate(9, Date.valueOf(payment.getPaymentDate()));

            stmt.executeUpdate();

            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                return keys.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public void create(Payment payment) {

        String sql = "INSERT INTO payment (courier_id, client_id, task_id, payment_type, amount, days_worked, week_start, week_end, payment_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, payment.getCourierId());
            stmt.setInt(2, payment.getClientId());
            stmt.setInt(3, payment.getTaskId());
            stmt.setString(4, payment.getPaymentType());
            stmt.setDouble(5, payment.getAmount());
            stmt.setInt(6, payment.getDaysWorked());

            // week_start
            if (payment.getWeekStart() != null) {
                stmt.setDate(7, Date.valueOf(payment.getWeekStart()));
            } else {
                stmt.setNull(7, Types.DATE);
            }

            // week_end
            if (payment.getWeekEnd() != null) {
                stmt.setDate(8, Date.valueOf(payment.getWeekEnd()));
            } else {
                stmt.setNull(8, Types.DATE);
            }

            // payment_date
            stmt.setDate(9, Date.valueOf(payment.getPaymentDate()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Payment> findAll() {
        List<Payment> list = new ArrayList<>();

        String sql = "SELECT * FROM payment";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapPayment(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Payment findById(int id) {

        String sql = "SELECT * FROM payment WHERE payment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapPayment(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Payment> findByCourierId(int courierId) {
        List<Payment> list = new ArrayList<>();

        String sql = "SELECT * FROM payment WHERE courier_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, courierId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapPayment(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void delete(int id) {

        String sql = "DELETE FROM payment WHERE payment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Payment mapPayment(ResultSet rs) throws SQLException {
        Payment p = new Payment();

        p.setPaymentId(rs.getInt("payment_id"));
        p.setCourierId(rs.getInt("courier_id"));
        p.setClientId(rs.getInt("client_id"));
        p.setTaskId(rs.getInt("task_id"));
        p.setPaymentType(rs.getString("payment_type"));
        p.setAmount(rs.getDouble("amount"));
        p.setDaysWorked(rs.getInt("days_worked"));

        // week_start
        Date ws = rs.getDate("week_start");
        p.setWeekStart(ws != null ? ws.toLocalDate() : null);

        // week_end
        Date we = rs.getDate("week_end");
        p.setWeekEnd(we != null ? we.toLocalDate() : null);

        // payment_date
        Date pd = rs.getDate("payment_date");
        p.setPaymentDate(pd != null ? pd.toLocalDate() : null);

        return p;
    }
}