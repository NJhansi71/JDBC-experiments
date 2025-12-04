package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String dbUrl = "jdbc:mysql://localhost:3306/appusers";
    private static final String username = "root";
    private static final String password = "jhansi";

    public  static Connection getconnection() throws SQLException{
        return DriverManager.getConnection(dbUrl,username,password);
    }
}
