package com.jspiders.demo;

import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Scanner;

public class HQLDemo2 {
    public  static void login()
    {
        Scanner s1=new Scanner(System.in);
        System.out.println("Ebter mob");
        String mob=s1.next();
        System.out.println("enter pass");
        String pass=s1.next();
        String findbymobAndpass="FROM Users us WHERE us.mob=:mob And us.pass:pass";
        Session session=session.opensession();
        Query<Users> query=session.createQuery(findbymobAndpass, Users.class);
        query.setParameter('mob','mob');
        query.setParameter('pass','pass');
        Users users=Query.UniqueResult();
        if (Users!=null){
            System.out.println("Login success");
        }
    }

    public static void main(String[] args) {


    }
}
