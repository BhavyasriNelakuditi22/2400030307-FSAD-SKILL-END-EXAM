package com.klef.fsad.exam.endsemproj;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Scanner;

public class ClientDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Insert  2.Delete");
        int ch = sc.nextInt();

        Session s = HibernateUtil.getFactory().openSession();
        Transaction t = s.beginTransaction();

        if (ch == 1) {
            Inventory i = new Inventory();

            sc.nextLine();
            System.out.print("Enter Name: ");
            i.setName(sc.nextLine());

            System.out.print("Enter Description: ");
            i.setDescription(sc.nextLine());

            System.out.print("Enter Status: ");
            i.setStatus(sc.nextLine());

            s.persist(i);   

            System.out.println("Inserted!");
        }

        else if (ch == 2) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            Inventory i = s.get(Inventory.class, id);

            if (i != null) {
                s.remove(i);   
                System.out.println("Deleted!");
            } else {
                System.out.println("Not Found!");
            }
        }

        t.commit();   
        s.close();    
    }
}