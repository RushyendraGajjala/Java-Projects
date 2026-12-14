package com.rishi.main;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rishi.model.Student;

public class LaunchApp {
	public static void main(String[] args) {
		Configuration cfg = null;
		SessionFactory sf = null;
		Session session = null;
		Transaction trans = null;
		boolean flag = false;

		try {

			cfg = new Configuration();
			cfg.configure();
			sf = cfg.buildSessionFactory();
			session = sf.openSession();
			
			Student s = new Student();
			s.setId(5);
			s.setName("Abhi");
			s.setCity("Ongole");
			
			trans = session.beginTransaction();
			session.persist(s);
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