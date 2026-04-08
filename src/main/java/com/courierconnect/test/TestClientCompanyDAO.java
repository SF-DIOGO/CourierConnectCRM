package com.courierconnect.test;

import com.courierconnect.dao.ClientCompanyDAO;
import com.courierconnect.model.ClientCompany;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestClientCompanyDAO {

    private final ClientCompanyDAO dao = new ClientCompanyDAO();

    @Test
    public void testFindByEmail() {
        ClientCompany c = dao.findByEmail("client@example.com");
        Assertions.assertNotNull(c);
    }

    @Test
    public void testFindById() {
        ClientCompany c = dao.findById(1);
        Assertions.assertNotNull(c);
    }

    @Test
    public void testFindAll() {
        Assertions.assertNotNull(dao.findAll());
    }
}