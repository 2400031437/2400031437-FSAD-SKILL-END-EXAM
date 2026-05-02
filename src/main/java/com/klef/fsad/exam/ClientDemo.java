package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Ticket.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        System.out.println("Enter Ticket ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Ticket Name:");
        String name = sc.nextLine();

        System.out.println("Enter Ticket Status:");
        String status = sc.nextLine();

        Ticket t = new Ticket(id, name, new Date(), status);

        Transaction tx = session.beginTransaction();
        session.persist(t);
        tx.commit();

        System.out.println("Record Inserted Successfully!");

        System.out.println("Do you want to update this record? (yes/no)");
        String choice = sc.nextLine();

        if(choice.equalsIgnoreCase("yes"))
        {
            System.out.println("Enter ID to update:");
            int uid = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter New Name:");
            String newName = sc.nextLine();

            System.out.println("Enter New Status:");
            String newStatus = sc.nextLine();

            Transaction tx2 = session.beginTransaction();

            String hql = "update Ticket set name=?1, status=?2 where id=?3";

            Query query = session.createQuery(hql);

            query.setParameter(1, newName);
            query.setParameter(2, newStatus);
            query.setParameter(3, uid);

            int rows = query.executeUpdate();

            tx2.commit();

            if(rows > 0)
            {
                System.out.println("Record Updated Successfully!");
            }
            else
            {
                System.out.println("No record found with given ID.");
            }
        }

        session.close();
        sf.close();
        sc.close();
    }
}