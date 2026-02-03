package com.kodnest.GettingAllData;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {
    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure("hibernate.cfg.xml")
                                   .buildSessionFactory();

        Session session = factory.openSession();
        
        Transaction transaction = session.beginTransaction();

        // ✅ Use ENTITY CLASS NAME, not table name
        String hql = "from KodnestStudent where id > 1";
        Query<KodnestStudent> query =
                session.createQuery(hql, KodnestStudent.class);

        List<KodnestStudent> students = query.getResultList();
        
        for(KodnestStudent ref : students) {
        	System.out.println(ref);
        }
        
        transaction.commit();
        session.close();
        factory.close();
    }
}
