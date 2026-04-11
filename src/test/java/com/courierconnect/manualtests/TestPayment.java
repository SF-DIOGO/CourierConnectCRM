package com.courierconnect.manualtests;

import com.courierconnect.dao.PaymentDAO;
import com.courierconnect.model.Payment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TestPayment {

    private static LocalDate parseDate(String dmy) {
        return LocalDate.parse(dmy, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public static void main(String[] args) {

        PaymentDAO dao = new PaymentDAO();

        Payment p = new Payment();
        p.setCourierId(2);
        p.setWeekStart(parseDate("01/01/2024"));
        p.setWeekEnd(parseDate("07/01/2024"));
        p.setDaysWorked(5);
        p.setAmount(5 * 160.0);
        p.setPaymentType("Courier");
        p.setPaymentDate(parseDate("08/01/2024"));

        dao.create(p);

        System.out.println("Payment created! ID: " + p.getPaymentId());
        System.out.println("--- TEST FINISHED ---");
    }
}