package com.codegnan.factories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private static final String URL =
        "jdbc:mysql://localhost:3306/movie_management?useSSL=false&serverTimezone=Asia/Kolkata";

    private static final String USER = "root";
    private static final String PASSWORD = "tiger"; // 🔴 use YOUR MySQL password

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("🟢 MySQL Driver Loaded");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        System.out.println("🟢 Database Connected");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
