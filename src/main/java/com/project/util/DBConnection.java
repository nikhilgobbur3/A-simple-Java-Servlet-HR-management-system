package com.project.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/HR",
                "root",
                "22556688Ay@"
            );
            
            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
