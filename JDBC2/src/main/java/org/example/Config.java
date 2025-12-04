package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import javax.sql.DataSource;
import java.sql.Connection;

public class Config {
    private  static final String dburl="jdbc:mysql://localhost:3306/appusers";
    private  static final String username="root";
    private  static final  String password="jhansi";



        public static DataSource getConnection() {

            static
            {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(dburl);
            config.setUsername(username);
            config.setPassword(password);

            config.setMaximumPoolSize(10);
            config.setMinimumIdle(5);
            config.setConnectionTimeout(30000);
            config.setIdleTimeout(600000);
            ds = new HikariDataSource(config);
            System.out.println("Connection pool created");
        }
        return ds;
        }

    }


