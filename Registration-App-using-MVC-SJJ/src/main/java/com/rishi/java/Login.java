package com.rishi.java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

@WebServlet("/Login")
public class Login extends HttpServlet {

	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String mail = req.getParameter("mail");
		String pass = req.getParameter("pass");
		
		Model model = new Model();
		
		model.setMail(mail);
		model.setPass(pass);
		
		try {

			Object[] data = model.login(mail, pass);
			
			if(data != null) {
				String username = (String) data[0];
				String ucity = (String) data[1];
				String umail = (String) data[2]; 
				
				HttpSession session = req.getSession();
				session.setAttribute("uname", username);
				session.setAttribute("mail", umail);
				session.setAttribute("city", ucity);
				
				res.sendRedirect("/Registration-App-using-MVC-SJJ/Home.jsp");
			} else {
				
				HttpSession session = req.getSession();
				session.setAttribute("error", "Invalid Username or Password");
				res.sendRedirect("/Registration-App-using-MVC-SJJ/login.jsp");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
