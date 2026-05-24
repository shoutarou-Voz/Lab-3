package com.lab3.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL  = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=lab3db;"
            + "encrypt=false;"
            + "trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASS = "hieu150807"; // đổi theo password của bạn

    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy MSSQL JDBC Driver!", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
