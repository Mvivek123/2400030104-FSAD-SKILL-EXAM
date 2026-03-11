package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Service s = new Service();
        s.setName("Cloud Service");
        s.setDate(new Date());
        s.setStatus("Active");
        s.setDescription("AWS");

        session.save(s);

        tx.commit();

        System.out.println("Record Inserted");

        session.beginTransaction();

        Query<?> q = session.createQuery(
        "update Service set name=:name,status=:status where id=:id");

        q.setParameter("name","Updated Service");
        q.setParameter("status","Completed");
        q.setParameter("id",1);

        int result = q.executeUpdate();

        session.getTransaction().commit();

        System.out.println(result + " Record Updated");

        session.close();
        sf.close();
    }
}