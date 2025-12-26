package com.jsp.HqlOperations.Driver;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.jsp.HqlOperations.Entity.Developer;

public class DeveloperDriver {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("pg");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {

            System.out.println("\n====== WELCOME TO PROFILE PORTAL ======");
            System.out.println("1. INSERT NEW DEVELOPER");
            System.out.println("2. UPDATE NAME BY ID");
            System.out.println("3. UPDATE GENDER BY ID");
            System.out.println("4. UPDATE SALARY BY ID");
            System.out.println("5. UPDATE NAME & GENDER BY ID");
            System.out.println("6. DELETE ALL DEVELOPERS");
            System.out.println("7. DELETE DEVELOPER BY ID");
            System.out.println("8. DISPLAY ALL DEVELOPERS");
            System.out.println("9. DISPLAY DEVELOPER BY ID");
            System.out.println("10. EXIT");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1: // INSERT
                System.out.print("Enter id: ");
                int id = sc.nextInt();
                System.out.print("Enter name: ");
                String name = sc.next();
                System.out.print("Enter salary: ");
                double salary = sc.nextDouble();
                System.out.print("Enter gender: ");
                String gender = sc.next();
                System.out.print("Enter skill: ");
                String skill = sc.next();

                Developer dev = new Developer(id, name, salary, gender, skill);

                et.begin();
                em.persist(dev);
                et.commit();

                System.out.println("Developer Inserted Successfully");
                break;

            case 2: // UPDATE NAME
                System.out.print("Enter id: ");
                int uid = sc.nextInt();
                System.out.print("Enter new name: ");
                String uname = sc.next();

                et.begin();
                Query q1 = em.createQuery(
                        "update Developer d set d.name=?1 where d.id=?2");
                q1.setParameter(1, uname);
                q1.setParameter(2, uid);
                int r1 = q1.executeUpdate();
                et.commit();

                System.out.println(r1 != 0 ? "Name Updated" : "Record Not Found");
                break;

            case 3: // UPDATE GENDER
                System.out.print("Enter id: ");
                int gid = sc.nextInt();
                System.out.print("Enter new gender: ");
                String gend = sc.next();

                et.begin();
                Query q2 = em.createQuery(
                        "update Developer d set d.gender=?1 where d.id=?2");
                q2.setParameter(1, gend);
                q2.setParameter(2, gid);
                int r2 = q2.executeUpdate();
                et.commit();

                System.out.println(r2 != 0 ? "Gender Updated" : "Record Not Found");
                break;

            case 4: // UPDATE SALARY
                System.out.print("Enter id: ");
                int sid = sc.nextInt();
                System.out.print("Enter new salary: ");
                double sal = sc.nextDouble();

                et.begin();
                Query q3 = em.createQuery(
                        "update Developer d set d.salary=?1 where d.id=?2");
                q3.setParameter(1, sal);
                q3.setParameter(2, sid);
                int r3 = q3.executeUpdate();
                et.commit();

                System.out.println(r3 != 0 ? "Salary Updated" : "Record Not Found");
                break;

            case 5: // UPDATE NAME & GENDER
                System.out.print("Enter id: ");
                int id5 = sc.nextInt();
                System.out.print("Enter new name: ");
                String n5 = sc.next();
                System.out.print("Enter new gender: ");
                String g5 = sc.next();

                et.begin();
                Query q4 = em.createQuery(
                        "update Developer d set d.name=?1, d.gender=?2 where d.id=?3");
                q4.setParameter(1, n5);
                q4.setParameter(2, g5);
                q4.setParameter(3, id5);
                int r4 = q4.executeUpdate();
                et.commit();

                System.out.println(r4 != 0 ? "Updated Successfully" : "Record Not Found");
                break;

            case 6: // DELETE ALL
                et.begin();
                Query q5 = em.createQuery("delete from Developer");
                int r5 = q5.executeUpdate();
                et.commit();

                System.out.println(r5 + " Records Deleted");
                break;

            case 7: // DELETE BY ID
                System.out.print("Enter id: ");
                int did = sc.nextInt();

                et.begin();
                Query q6 = em.createQuery(
                        "delete from Developer d where d.id=?1");
                q6.setParameter(1, did);
                int r6 = q6.executeUpdate();
                et.commit();

                System.out.println(r6 != 0 ? "Deleted Successfully" : "Record Not Found");
                break;

            case 8: // DISPLAY ALL
                Query q7 = em.createQuery("from Developer");
                List<Developer> list = q7.getResultList();

                for (Developer d : list) {
                    System.out.println(d.getId() + " " + d.getName() + " "
                            + d.getSalary() + " " + d.getGender() + " " + d.getSkill());
                }
                break;

            case 9: // DISPLAY BY ID
                System.out.print("Enter id: ");
                int fid = sc.nextInt();

                Developer d = em.find(Developer.class, fid);
                if (d != null) {
                    System.out.println(d.getId() + " " + d.getName() + " "
                            + d.getSalary() + " " + d.getGender() + " " + d.getSkill());
                } else {
                    System.out.println("Record Not Found");
                }
                break;

            case 10:
                exit = true;
                System.out.println("Thank You ");
                break;

            default:
                System.out.println("Invalid Choice");
            }
        }

        em.close();
        emf.close();
        sc.close();
    }
}
