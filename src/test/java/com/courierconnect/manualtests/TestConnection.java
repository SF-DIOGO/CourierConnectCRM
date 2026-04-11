package com.courierconnect.manualtests;

import com.courierconnect.util.DBConnection;
import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        System.out.println(conn != null ? "Connection successful!" : "Connection failed.");
    }
}
