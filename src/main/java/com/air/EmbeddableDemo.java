package com.air;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmbeddableDemo {

	public static void main(String[] args) {

		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		Student s1 = new Student(1,"basha", 9052086733l);
		Course c1 = new Course(1001,"hibernate","1hr");
		s1.setCourse(c1);
		
		Student s2 = new Student(2,"Dosha", 9052086733l);
		Course c2 = new Course(1002,"hibernate","2hr");
		s2.setCourse(c2);
		
		Student s3 = new Student(3,"Ghosha", 9052086733l);
		Course c3 = new Course(1003,"hibernate","3hr");
		s3.setCourse(c3);
		
		session.save(s1);
		session.save(s2);
		session.save(s3);
		
		transaction.commit();
		
		Student st = session.get(Student.class, 1);
		System.out.println(st.getSid());
		System.out.println(st.getSname());
		System.out.println(st.getScontact());
		
		System.out.println(st.getCourse().getCid());
		System.out.println(st.getCourse().getCname());
		System.out.println(st.getCourse().getCduration());
		
//		Course course = st.getCourse();
//		System.out.println(course.getCid());
		
		session.close();
		factory.close();
		
	}

}
