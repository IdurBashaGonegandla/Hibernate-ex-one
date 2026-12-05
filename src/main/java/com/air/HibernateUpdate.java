package com.air;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateUpdate {

	public static void main(String[] args) {
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee e = session.get(Employee.class, 3);
		e.setEname("Basha");
		e.setEsalary(10000);
		
		session.update(e);
		
		transaction.commit();
		session.close();
		factory.close();
		

	}

}
