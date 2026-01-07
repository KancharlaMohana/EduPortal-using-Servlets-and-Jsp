package com.cdgn.connection;
import java.sql.*;

public class DBConnection {
    private static Connection con;

    public static Connection getConnection() throws ClassNotFoundException, SQLException {

                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/educonnect","root","root");
        return con;
    }
}
