package com.rishi.main;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rishi.model.Student;

public class LaunchApp {
	public static void main(String[] args) {
		SessionFactory sf = null;
		Session session = null;
		Transaction trans = null;
		boolean flag = false;
		
		try {

			sf = new Configuration()
						.configure()
						.addAnnotatedClass(Student.class)
						.buildSessionFactory();
			
			session = sf.openSession();
			
			trans = session.beginTransaction();
			
			Student s = new Student();
			s.setId(3);
			s.setName("Uday");
			s.setCity("Hyderabad");
			
			session.merge(s);
//			session.remove(s);
			flag = true;
			
		} catch(HibernateException he) {
			he.printStackTrace();
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			if(flag == true) {
				trans.commit();
			} else {
				trans.rollback();
			}
			session.close();
			sf.close();
		}
	}
}