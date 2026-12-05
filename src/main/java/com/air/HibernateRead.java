package com.air;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class HibernateRead {

	public static void main(String[] args) {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
//		Employee object
		Employee e1 = new Employee(8,"Idrus",500);
//		For inseting values into table
		session.save(e1);
		
		
	
//		For Retrieving values from database
//		Here you can retrieving only one record
//		If you want all records,you should use HQL 
		Employee e = session.get(Employee.class, 7);
		System.out.println(e.getEid());
		System.out.println(e.getEname());
		System.out.println(e.getEsalary());
		
		transaction.commit();
		
		Query<Employee> query = session.createQuery("from Employee", Employee.class);
		List<Employee> list = query.getResultList();
		
		for(Employee ee : list) {
			System.out.println(ee.getEid());
			System.out.println(ee.getEname());
			System.out.println(ee.getEsalary());
		}
		
		session.close();
		factory.close();
	
	}

}
