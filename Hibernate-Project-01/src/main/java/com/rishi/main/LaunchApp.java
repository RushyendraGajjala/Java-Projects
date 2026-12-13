package com.rishi.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.rishi.model.Student;

public class LaunchApp {
	public static void main(String[] args) {
		
		//Step-01 Configuration Object
		 Configuration cfg = new Configuration();
		 
		 //Step-02 Configure hibernate.cfg.xml file to Configuration Object
		 cfg.configure(); //cfg.configure("param"); only should pass param when the config name is other than "hibernate.cfg.xml"
		 
		 //Step-03 Create SessionFactory Object
		 SessionFactory sf = cfg.buildSessionFactory();
		 
		 //Step-04 Get the Session Object from Session factory
		 Session session = sf.openSession();
		 
		 //Step-05 Begin the Transaction within session (For non-select queries)
		 Transaction transaction = session.beginTransaction();
		 
		 Student student = new Student();
		 
		 student.setsId(3);
		 student.setsName("Billie");
		 student.setsCity("Los Angeles");
		 
		 //Step-06 Perform Operation
		 session.persist(student);
		 
		 //Step-07 Performing transaction operations
		 transaction.commit();
		 
		 //step-08 Close the resources
		 session.close();
		 
	}
}