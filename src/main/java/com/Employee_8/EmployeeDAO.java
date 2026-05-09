package com.Employee_8;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;


public class EmployeeDAO {

    // Save
    public void save(Employee e) {

        Session session =
                HibernateConfig.getFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.save(e);

        tx.commit();
        session.close();

        System.out.println("Employee Added");
    }

    // Display
    public void displayAll() {

        Session session =
                HibernateConfig.getFactory().openSession();

        Query<Employee> q =
                session.createQuery("from Employee",
                        Employee.class);

        List<Employee> list = q.list();

        list.forEach(System.out::println);

        session.close();
    }

    // Get By ID
    public void getById(int id) {

        Session session =
                HibernateConfig.getFactory().openSession();

        Employee e =
                session.get(Employee.class, id);

        System.out.println(e);

        session.close();
    }

    // Update Salary
    public void updateSalary(int id, double sal) {

        Session session =
                HibernateConfig.getFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee e =
                session.get(Employee.class, id);

        if (e != null) {

            e.setSalary(sal);

            session.update(e);

            System.out.println("Salary Updated");
        }

        tx.commit();
        session.close();
    }

    // Delete
    public void deleteEmployee(int id) {

        Session session =
                HibernateConfig.getFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee e =
                session.get(Employee.class, id);

        if (e != null) {

            session.delete(e);

            System.out.println("Employee Deleted");
        }

        tx.commit();
        session.close();
    }
}