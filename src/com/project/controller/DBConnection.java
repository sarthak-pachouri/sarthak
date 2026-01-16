package com.project.controller;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC",
                    "root",           
                    "123456"    
                );
}
        } catch (Exception e) {
            e.printStackTrace();
}
return conn;
}
}