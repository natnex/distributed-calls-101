package com.rmi02lab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    private final static String url= "jdbc:mysql://localhost:3306/distributed";
    private final static String username = "root";
    private final static String password = "";
    private Db(){}
    public static Connection getConnection() throws SQLException {
       return DriverManager.getConnection(url, username, password);
    }
}
