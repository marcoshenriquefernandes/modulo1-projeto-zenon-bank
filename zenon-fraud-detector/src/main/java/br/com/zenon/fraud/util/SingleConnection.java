package br.com.zenon.fraud.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SingleConnection {

    private static Connection conn;

    public static Connection connect() {

        try {
            if (conn == null || conn.isClosed())
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3307/fraud_detector", "root", "12345678");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;
    }
}
