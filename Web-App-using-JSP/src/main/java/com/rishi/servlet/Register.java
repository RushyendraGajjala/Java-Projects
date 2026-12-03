package com.rishi.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@WebServlet("/Register")
public class Register extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		IO.println("Control in servlet");
		
		String uname = req.getParameter("uname");
		String city = req.getParameter("city");
		String mail = req.getParameter("mail");
		String pass = req.getParameter("pass");
		
		Connection conn = null;
		PreparedStatement s = null;
		PrintWriter writer = resp.getWriter();
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/servlet_and_jdbc";
			String username = "root";
			String password = "340618";
			conn = DriverManager.getConnection(url, username, password);
			
			s = conn.prepareStatement("INSERT INTO USER_REGISTRATION(USERNAME, CITY, MAIL, PASSWORD) VALUES(?, ?, ?, ?)");
			s.setString(1, uname);
			s.setString(2, city);
			s.setString(3, mail);
			s.setString(4, pass);
			
			int executeUpdate = s.executeUpdate();
			
			
			if(executeUpdate != 0) {
				writer.println("<h1>Registration Success!</h1>");
			} else {
				writer.println("<h1>Registration Failed!</h1>");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			
			writer.close();
			
			try {
				conn.close();
				s.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
		}
		
		
	}

}
