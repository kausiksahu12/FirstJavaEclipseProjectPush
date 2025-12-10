package com.kodnest.HibernateProject;
import java.util.Scanner;
import org.hibernate.cfg.Configuration;
import org.hibernate.*;
public class StudentMainApp {
	public static void main(String [] args) {
		System.out.println("Enter the Student Name, marks and Email");
		Scanner sc = new Scanner(System.in);
		
		
		Student s1 = new Student(sc.next(),sc.nextInt(),sc.next());
		
		// 7 Step foolow in the Hibernate 
		
		Configuration configuration = new Configuration();
		configuration.configure("Hibernate.cfg.xml");
		
		SessionFactory sessionFactory = configuration.buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		Student ref = session.get(Student.class,1);
		System.out.println(ref.getId()+" "+ref.getName()+" "+ref.getMarks()+ " " + ref.getEmail());
		session.persist(s1);
		transaction.commit();
		session.close();
		sessionFactory.close();
		
		}
}
