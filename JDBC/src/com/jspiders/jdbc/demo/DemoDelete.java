package com.jspiders.jdbc.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoDelete {
    public static void main(String[] args) {
        System.out.println("Program starts...");

        String dbUrl = "jdbc:mysql://localhost:3306/appusers";
        String username = "root";
        String password = "jhansi";
        String deleteSql = "Delete from appusers.users where mobile = '7654543210';";

        try
        {
            Connection con = DriverManager.getConnection(dbUrl,username,password);
            System.out.println("Connected to appusers-db successfully");
            Statement stm1 = con.createStatement();
            int rowsAffected = stm1.executeUpdate(deleteSql);
            System.out.println(rowsAffected+" row(s) deleted");
        }
        catch (SQLException e)
        {
            e.printStackTrace();
            System.out.println("Unable to connect to appusers-db ");
        }

        System.out.println("Program ends...");

    }
}


