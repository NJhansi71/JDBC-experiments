package com.jspiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DemoInsert {

        public static void main(String[] args) {
            System.out.println("program starts...");
            String dburl="jdbc:mysql://localhost:3306/appusers";
            String username="root";
            String password="jhansi";
            String insertSql="insert into appusers.users values" +
                    "(0,'DeleteUser','7654543210','pass789');";
            try{
                Connection con= DriverManager.getConnection(dburl,username,password);
                System.out.println("Connected to appusers-db successfull");
                Statement stm1=con.createStatement();
                int rowAffected=stm1.executeUpdate(insertSql);
                System.out.println(rowAffected+"row(s) added");
            }
            catch (SQLException e)
            {
                e.printStackTrace();
                System.out.println("unable to connect to appusers-db");
            }
            System.out.println("program ends.... ");

        }
    }

