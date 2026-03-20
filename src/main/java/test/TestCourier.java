package test;

import dao.CourierDAO;
import model.Courier;

public class TestCourier {
    public static void main(String[] args) {

        CourierDAO courierDAO = new CourierDAO();

        // 1. CREATE
        Courier newCourier = new Courier("John Smith", "Motorbike", true, 120.00);
        courierDAO.addCourier(newCourier);

        // 2. READ ALL
        System.out.println("\n--- LIST OF COURIERS ---");
        for (Courier c : courierDAO.getAllCouriers()) {
            System.out.println(c);
        }

        // 3. READ BY ID
        System.out.println("\n--- FETCHING COURIER WITH ID 1 ---");
        Courier c1 = courierDAO.getCourierById(1);
        System.out.println(c1);

        // 4. UPDATE
        if (c1 != null) {
            c1.setAvailable(false);
            c1.setDailyRate(150.00);
            courierDAO.updateCourier(c1);

            System.out.println("\nCourier updated:");
            System.out.println(courierDAO.getCourierById(1));
        }

        // 5. DELETE
        System.out.println("\n--- DELETING COURIER WITH ID 1 ---");
        courierDAO.deleteCourier(1);

        // 6. FINAL LIST
        System.out.println("\n--- FINAL LIST OF COURIERS ---");
        for (Courier c : courierDAO.getAllCouriers()) {
            System.out.println(c);
        }
    }
}
