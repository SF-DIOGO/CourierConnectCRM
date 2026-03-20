package test;

import dao.PaymentDAO;
import model.Payment;

import java.time.LocalDateTime;

public class TestPayment {
    public static void main(String[] args) {

        PaymentDAO dao = new PaymentDAO();

        // ADD PAYMENT
        Payment p = new Payment(2, 5, 5.00, "Extra Class", LocalDateTime.now());
        dao.addPayment(p);

        // LIST ALL
        System.out.println("\n--- LIST OF PAYMENTS ---");
        dao.getAllPayments().forEach(System.out::println);

        // GET BY ID
        System.out.println("\n--- FETCH PAYMENT WITH ID 1 ---");
        System.out.println(dao.getPaymentById(1));

        // UPDATE
        Payment update = new Payment(1, 2, 5, 10.00, "Updated Payment", LocalDateTime.now());
        update.setPaymentId(1);
        dao.updatePayment(update);

        // DELETE
        System.out.println("\n--- DELETING PAYMENT WITH ID 1 ---");
        dao.deletePayment(1);

        // FINAL LIST
        System.out.println("\n--- FINAL LIST OF PAYMENTS ---");
        dao.getAllPayments().forEach(System.out::println);
    }
}