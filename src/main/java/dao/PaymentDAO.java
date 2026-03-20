package dao;

import model.Payment;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public void addPayment(Payment payment) {
        String sql = "INSERT INTO payment (client_id, task_id, amount, payment_type, payment_date) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, payment.getClientId());
            stmt.setInt(2, payment.getTaskId());
            stmt.setDouble(3, payment.getAmount());
            stmt.setString(4, payment.getPaymentType());
            stmt.setTimestamp(5, Timestamp.valueOf(payment.getPaymentDate()));

            stmt.executeUpdate();
            System.out.println("Payment added successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Payment getPaymentById(int id) {
        String sql = "SELECT * FROM payment WHERE payment_id = ?";
        Payment payment = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                payment = new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("client_id"),
                        rs.getInt("task_id"),
                        rs.getDouble("amount"),
                        rs.getString("payment_type"),
                        rs.getTimestamp("payment_date").toLocalDateTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payment;
    }

    public List<Payment> getAllPayments() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT * FROM payment";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Payment payment = new Payment(
                        rs.getInt("payment_id"),
                        rs.getInt("client_id"),
                        rs.getInt("task_id"),
                        rs.getDouble("amount"),
                        rs.getString("payment_type"),
                        rs.getTimestamp("payment_date").toLocalDateTime()
                );
                list.add(payment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public void updatePayment(Payment payment) {
        String sql = "UPDATE payment SET client_id=?, task_id=?, amount=?, payment_type=?, payment_date=? WHERE payment_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, payment.getClientId());
            stmt.setInt(2, payment.getTaskId());
            stmt.setDouble(3, payment.getAmount());
            stmt.setString(4, payment.getPaymentType());
            stmt.setTimestamp(5, Timestamp.valueOf(payment.getPaymentDate()));
            stmt.setInt(6, payment.getPaymentId());

            stmt.executeUpdate();
            System.out.println("Payment updated successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePayment(int id) {
        String sql = "DELETE FROM payment WHERE payment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Payment deleted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}