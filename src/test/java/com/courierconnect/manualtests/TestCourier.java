package com.courierconnect.manualtests;

import com.courierconnect.model.Courier;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestCourier {

    @Test
    public void testCourierModel() {

        Courier courier = new Courier(
                1,
                "John Doe",
                "john@example.com",
                "07123456789",
                "Motorbike",
                1,
                160.0,
                5
        );

        Assertions.assertEquals("John Doe", courier.getName());
        Assertions.assertEquals("Motorbike", courier.getVehicleType());
        Assertions.assertEquals(1, courier.getAvailable());
        Assertions.assertEquals(160.0, courier.getDailyRate());
        Assertions.assertEquals(5, courier.getDaysWorked());
    }
}