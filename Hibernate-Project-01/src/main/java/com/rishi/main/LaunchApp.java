package com.rishi.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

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
		 
		 
		
		
	}
}