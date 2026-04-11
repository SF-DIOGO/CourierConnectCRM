package com.courierconnect.test;

import com.courierconnect.model.ClientCompany;
import com.courierconnect.service.ClientCompanyService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ClientServiceTest {

    private final ClientCompanyService service = new ClientCompanyService();

    @Test
    public void testFindClientByEmail() {
        ClientCompany c = service.findByEmail("client@example.com");
        Assertions.assertNotNull(c);
    }

    @Test
    public void testFindClientById() {
        ClientCompany c = service.findById(1);
        Assertions.assertNotNull(c);
    }
}