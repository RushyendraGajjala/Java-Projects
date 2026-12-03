package com.rishi.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Iterator;

public class JdbcUtil {
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() throws SQLException {
		String url = "jdbc:mysql://localhost:3306/servlet_and_jdbc";
		String username = "root";
		String password = "340618";
		
		return DriverManager.getConnection(url, username, password);
	}
	
	public static void closeResource(Connection connect, Statement stmt) throws SQLException {
		
		if(connect != null) {
			connect.close();
		}
		if(stmt != null) {
			stmt.close();
		}
		
	}
	
	
}