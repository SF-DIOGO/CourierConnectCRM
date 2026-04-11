package com.courierconnect.util;

import java.util.Map;

public class PostcodeCoordinates {

    public static final Map<String, Coordinates> MAP = Map.ofEntries(

            Map.entry("LU71RW", new Coordinates(51.9170, -0.6610)),
            Map.entry("LU73BT", new Coordinates(51.9075, -0.6562)),
            Map.entry("LU70AA", new Coordinates(51.9261, -0.6674)),

            Map.entry("HA11XH", new Coordinates(51.5790, -0.3360)),
            Map.entry("HA35NN", new Coordinates(51.5948, -0.3341)),
            Map.entry("HA20DU", new Coordinates(51.5662, -0.3527)),

            Map.entry("HP11AA", new Coordinates(51.7520, -0.4721)),
            Map.entry("HP24AA", new Coordinates(51.7601, -0.4498)),
            Map.entry("HP39AA", new Coordinates(51.7352, -0.4693)),

            Map.entry("MK23AA", new Coordinates(52.0150, -0.7340)),
            Map.entry("MK36DP", new Coordinates(52.0041, -0.7592)),
            Map.entry("MK58AA", new Coordinates(52.0159, -0.7870)),

            Map.entry("NW15DB", new Coordinates(51.5363, -0.1431)),
            Map.entry("NW32QX", new Coordinates(51.5533, -0.1657)),
            Map.entry("NW64BT", new Coordinates(51.5450, -0.1910)),

            Map.entry("SW1A1AA", new Coordinates(51.5010, -0.1416)),
            Map.entry("SW34SR", new Coordinates(51.4899, -0.1687)),
            Map.entry("SW72AZ", new Coordinates(51.4965, -0.1760)),

            Map.entry("EC1A1BB", new Coordinates(51.5202, -0.0970)),
            Map.entry("EC2A3LT", new Coordinates(51.5225, -0.0836))
    );

    public static Coordinates getCoordinates(String postcode) {
        return MAP.get(postcode);
    }
}
