package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class CilentDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Movie.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // Insert Record
        Transaction tx = session.beginTransaction();

        Movie m = new Movie(1,"RRR","2022","Released");
        session.save(m);

        tx.commit();

        // Update using HQL
        session.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);

        query.setParameter(1,"RRR Updated");
        query.setParameter(2,"Super Hit");
        query.setParameter(3,1);

        int result = query.executeUpdate();

        System.out.println("Rows Updated: "+result);

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}