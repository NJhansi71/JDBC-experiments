package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MovieDaoTests {
    public static void main(String[] args) {
        testAddMovie();
    }

    public static void testAddMovie()
    {
        System.out.println("Testing ADD Movie");
        try {
            MovieDaoImpl movieDao = new MovieDaoImpl();




            movieDao.addMovie();
            System.out.println("ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("ADD MOVIE Test FAILED");
        }
    }

}
