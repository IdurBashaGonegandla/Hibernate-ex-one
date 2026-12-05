package com.air;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateDelete {

	public static void main(String[] args) {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();

//		Employee object
		Employee e1 = new Employee(3, "Idrus", 500);
		Employee e2 = new Employee(4, "Idrus", 500);
		Employee e3 = new Employee(5, "Idrus", 500);

//		For Deleting vlaues from database
		session.delete(e2);
		session.delete(e1);
		session.delete(e3);

////		For Retrieving values from database
		Employee e = session.get(Employee.class, 2);
		session.delete(e);

		transaction.commit();

		session.close();
		factory.close();

	}

}
