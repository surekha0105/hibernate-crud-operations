package com.palle.Hibernatecrud;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.palle.Hibernatecrud.Entity.User;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Load Hibernate configuration
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session = sessionFactory.openSession();

        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== Hibernate CRUD Menu =====");
            System.out.println("1. Insert User");
            System.out.println("2. Read User");
            System.out.println("3. Update User");
            System.out.println("4. Delete User");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    insertUser(session, sc);
                    break;
                case 2:
                    readUser(session, sc);
                    break;
                case 3:
                    updateUser(session, sc);
                    break;
                case 4:
                    deleteUser(session, sc);
                    break;
                case 5:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        session.close();
        sessionFactory.close();
        sc.close();
    }

    // -------------------- Insert User --------------------
    private static void insertUser(Session session, Scanner sc) {
        Transaction transaction = session.beginTransaction();
        try {
            User user = new User();
            System.out.print("Enter ID: ");
            user.setId(sc.nextInt());
            sc.nextLine();
            System.out.print("Enter Name: ");
            user.setName(sc.nextLine());
            System.out.print("Enter Email: ");
            user.setEmail(sc.nextLine());
            System.out.print("Enter Password: ");
            user.setPassword(sc.nextLine());
            System.out.print("Enter Gender: ");
            user.setGender(sc.nextLine());
            System.out.print("Enter City: ");
            user.setCity(sc.nextLine());

            session.save(user);
            transaction.commit();
            System.out.println("✅ User inserted successfully!");
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace();
        }
    }

    // -------------------- Read User --------------------
    private static void readUser(Session session, Scanner sc) {
        System.out.print("Enter User ID to read: ");
        int id = sc.nextInt();
        User user = session.get(User.class, id);
        if (user != null) {
            printUser(user);
        } else {
            System.out.println("User not found!");
        }
    }

    // -------------------- Update User --------------------
    private static void updateUser(Session session, Scanner sc) {
        System.out.print("Enter User ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Transaction transaction = session.beginTransaction();
        try {
            User user = session.get(User.class, id);
            if (user != null) {
                System.out.print("Enter new Name: ");
                user.setName(sc.nextLine());
                System.out.print("Enter new Email: ");
                user.setEmail(sc.nextLine());
                System.out.print("Enter new Password: ");
                user.setPassword(sc.nextLine());
                System.out.print("Enter new Gender: ");
                user.setGender(sc.nextLine());
                System.out.print("Enter new City: ");
                user.setCity(sc.nextLine());

                session.update(user);
                transaction.commit();
                System.out.println("✅ User updated successfully!");
            } else {
                System.out.println("User not found!");
                transaction.rollback();
            }
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace();
        }
    }

    // -------------------- Delete User --------------------
    private static void deleteUser(Session session, Scanner sc) {
        System.out.print("Enter User ID to delete: ");
        int id = sc.nextInt();
        Transaction transaction = session.beginTransaction();
        try {
            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
                transaction.commit();
                System.out.println("🗑 User deleted successfully!");
            } else {
                System.out.println("User not found!");
                transaction.rollback();
            }
        } catch (Exception e) {
            transaction.rollback();
            e.printStackTrace();
        }
    }

    // -------------------- Helper Method --------------------
    private static void printUser(User user) {
        System.out.println("\n--- User Details ---");
        System.out.println("ID: " + user.getId());
        System.out.println("Name: " + user.getName());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Password: " + user.getPassword());
        System.out.println("Gender: " + user.getGender());
        System.out.println("City: " + user.getCity());
    }
}
