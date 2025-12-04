package com.jspiders.dao;

import com.jspiders.config.DBConfig;
import com.jspiders.entity.MovieEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MovieDaoImpl {
    public void addMovie()
    {
        System.out.println("Adding movie");
        Session session= DBConfig.getSession();

        Transaction transaction=session.beginTransaction();
        Object MovieEntity;
        session.persist(MovieEntity);
        transaction.commit();
        session.close();
    }


    public  void getMovie(Long movieId)
    {
        System.out.println("Finding Movie by id :"+movieId);
        Session session=DBConfig.getSession();
        session.close();
    }
    public  void updateMovie(long MovieId)
    {
        System.out.println("Updating Movie by id :"+MovieId);
        Session session=DBConfig.getSession();
        session.close();
    }
    public void deleteMovie(Long movieId)//delete
    {
        System.out.println("Deleting Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        session.close();
    }


}
