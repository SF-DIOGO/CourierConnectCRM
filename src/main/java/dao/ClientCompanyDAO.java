package dao;

import model.ClientCompany;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientCompanyDAO {

    public void create(ClientCompany company) {
        String sql = "INSERT INTO client_company (name, contact_person, phone, email, address) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, company.getName());
            stmt.setString(2, company.getContactPerson());
            stmt.setString(3, company.getPhone());
            stmt.setString(4, company.getEmail());
            stmt.setString(5, company.getAddress());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ClientCompany findById(int clientId) {
        String sql = "SELECT * FROM client_company WHERE client_id = ?";
        ClientCompany company = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clientId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                company = new ClientCompany();
                company.setClientId(rs.getInt("client_id"));
                company.setName(rs.getString("name"));
                company.setContactPerson(rs.getString("contact_person"));
                company.setPhone(rs.getString("phone"));
                company.setEmail(rs.getString("email"));
                company.setAddress(rs.getString("address"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return company;
    }

    public List<ClientCompany> findAll() {
        String sql = "SELECT * FROM client_company";
        List<ClientCompany> companies = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ClientCompany company = new ClientCompany();
                company.setClientId(rs.getInt("client_id"));
                company.setName(rs.getString("name"));
                company.setContactPerson(rs.getString("contact_person"));
                company.setPhone(rs.getString("phone"));
                company.setEmail(rs.getString("email"));
                company.setAddress(rs.getString("address"));

                companies.add(company);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return companies;
    }

    public void update(ClientCompany company) {
        String sql = "UPDATE client_company SET name = ?, contact_person = ?, phone = ?, email = ?, address = ? WHERE client_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, company.getName());
            stmt.setString(2, company.getContactPerson());
            stmt.setString(3, company.getPhone());
            stmt.setString(4, company.getEmail());
            stmt.setString(5, company.getAddress());
            stmt.setInt(6, company.getClientId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(int clientId) {
        String sql = "DELETE FROM client_company WHERE client_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, clientId);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}