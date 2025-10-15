package com.backend.interview.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// In com.backend.interview.util.DBconnection
public class DBconnection {
    // ADD "?useSSL=false" to the end of the URL
    private static final String URL = "jdbc:mysql://localhost:3306/employee_payroll?useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "haris##223";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}