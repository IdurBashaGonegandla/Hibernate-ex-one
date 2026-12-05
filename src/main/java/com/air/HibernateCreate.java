package com.air;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateCreate {

	public static void main(String[] args) {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
//		Employee object
		Employee e1 = new Employee(1,"Idrus",500);
		Employee e2 = new Employee(2,"Idrus",500);
		Employee e3 = new Employee(7,"Idrus",500);
//		For inseting values into table
		session.save(e1);
		session.save(e2);
		session.save(e3);
		
		transaction.commit();
		
		session.close();
		factory.close();
	
	}

}
