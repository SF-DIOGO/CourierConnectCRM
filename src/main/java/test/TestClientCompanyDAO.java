package test;

import dao.ClientCompanyDAO;
import model.ClientCompany;

public class TestClientCompanyDAO {
    public static void main(String[] args) {

        ClientCompanyDAO dao = new ClientCompanyDAO();

        // CREATE
        ClientCompany company = new ClientCompany();
        company.setName("Tech Logistics Ltd");
        company.setContactPerson("Matteo Almeida");
        company.setPhone("123456789");
        company.setEmail("contact@techlogistics.com");
        company.setAddress("123 Main Street, London");

        dao.create(company);
        System.out.println("Company created.");

        // READ ALL
        System.out.println("\nListing all companies:");
        dao.findAll().forEach(c ->
                System.out.println(c.getClientId() + " - " + c.getName())
        );

        // READ BY ID
        System.out.println("\nSearching company with ID 1:");
        ClientCompany found = dao.findById(1);
        if (found != null) {
            System.out.println("Found: " + found.getName());
        } else {
            System.out.println("No company found with ID 1.");
        }

        // UPDATE
        if (found != null) {
            found.setPhone("987654321");
            dao.update(found);
            System.out.println("Company updated.");
        }

        // DELETE
        System.out.println("\nDeleting company with ID 1:");
        dao.delete(1);
        System.out.println("Company deleted.");
    }
}