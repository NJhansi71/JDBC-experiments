package com.jspiders.jdbc.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TransactionDemo {
    private static final String dburl="jdbc:mysql://localhost:3306/appusers";
    private static final  String username="root";
    private static  final  String password="jhansi";
    private static Connection con=null;
    public static void main(String[] args) {
        System.out.println("program starts...");
        try {
            con= DriverManager.getConnection(dburl,username,password);
            con.setAutoCommit(false);
            System.out.println("Adding user");
            String insertSql="insert into appusers.users values" +
                    "(0,'TransactionUser','1000000000','pass768');";
            Statement stmt1=con.createStatement();
            stmt1.executeUpdate(insertSql);
            System.out.println("Adding user successfu");
            System.out.println("Update user");
            String updateSql="update appusers.users"+
                    "set mobile='2000000000' where mobile='7654543210';";
            Statement stm2=con.createStatement();
            int roeAffected=stm2.executeUpdate(updateSql);
            if(roeAffected == 0){
                throw new SQLException("user with moble number not found");
            }
            System.out.println("updating user successful for"+roeAffected+"user(s)");
            con.commit();
        }catch (SQLException e){
            try{
                con.rollback();
                System.err.println("Transaction failed");
                System.err.println("Rollback changes");
            }
            catch (SQLException ex){

            }
        }
        System.out.println("programs ends...");
    }

}
