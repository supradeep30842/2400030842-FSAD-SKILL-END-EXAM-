package com.klef.fsad.VehicleHibernateProject.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Vehicle.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {

            // INSERT
            session.beginTransaction();

            Vehicle v = new Vehicle("Car", "Tesla Model S", new Date(), "Available");
            session.save(v);

            session.getTransaction().commit();
            System.out.println("Inserted ID: " + v.getId());

            // UPDATE
            session.beginTransaction();

            Vehicle v2 = session.get(Vehicle.class, v.getId());

            if (v2 != null) {
                v2.setName("Updated Car");
                v2.setStatus("Sold");

                session.update(v2);
                System.out.println("Updated Successfully");
            }

            session.getTransaction().commit();

        } finally {
            session.close();
            factory.close();
        }
    }
}