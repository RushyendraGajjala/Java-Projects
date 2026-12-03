package com.rishi.java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Register")
public class Register extends HttpServlet {

	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String uname = req.getParameter("uname");
		String city  = req.getParameter("city");
		String mail  = req.getParameter("mail");
		String pass  = req.getParameter("pass");
		
		Model model = new Model();
		model.setUname(uname);
		model.setCity(city);
		model.setMail(mail);
		model.setPass(pass);
		
		HttpSession session = req.getSession();
		session.setAttribute("uname", uname);
		session.setAttribute("city", city);
		session.setAttribute("mail", mail);
		
		int row = model.register();
		if(row == 0) {
			resp.sendRedirect("/Registration-App-using-MVC-SJJ/failure.jsp");
		} else {
			resp.sendRedirect("/Registration-App-using-MVC-SJJ/success.jsp");
		}
		
		
	}

}
