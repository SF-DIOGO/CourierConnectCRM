package com.courierconnect.service;

import com.courierconnect.dao.PaymentDAO;
import com.courierconnect.model.Payment;

import java.time.LocalDate;
import java.util.List;

public class PaymentService {

    private PaymentDAO paymentDAO = new PaymentDAO();


    public int createCourierPayment(int courierId, int taskId, double amount, int daysWorked,
                                    LocalDate weekStart, LocalDate weekEnd) {

        Payment payment = new Payment();
        payment.setCourierId(courierId);
        payment.setClientId(0);
        payment.setTaskId(taskId);
        payment.setPaymentType("COURIER_PAYMENT");
        payment.setAmount(amount);
        payment.setDaysWorked(daysWorked);
        payment.setWeekStart(weekStart);
        payment.setWeekEnd(weekEnd);
        payment.setPaymentDate(LocalDate.now());

        return paymentDAO.createAndReturnId(payment);
    }


    public int createClientPayment(int clientId, int taskId, double amount, Integer courierId) {


        if (courierId == null || courierId == 0) {
            return -1;
        }

        Payment payment = new Payment();
        payment.setCourierId(courierId);
        payment.setClientId(clientId);
        payment.setTaskId(taskId);
        payment.setPaymentType("CLIENT_PAYMENT");
        payment.setAmount(amount);
        payment.setDaysWorked(0);
        payment.setWeekStart(null);
        payment.setWeekEnd(null);
        payment.setPaymentDate(LocalDate.now());

        return paymentDAO.createAndReturnId(payment);
    }

    public List<Payment> findByCourierId(int courierId) {
        return paymentDAO.findByCourierId(courierId);
    }

    public List<Payment> getAllPayments() {
        return paymentDAO.findAll();
    }

}