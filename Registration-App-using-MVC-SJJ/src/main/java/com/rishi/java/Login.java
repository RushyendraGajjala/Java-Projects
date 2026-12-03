package com.rishi.java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Login")
public class Login extends HttpServlet {

	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String mail = req.getParameter("mail");
		String pass = req.getParameter("pass");
		
		Model model = new Model();
		
		model.setMail(mail);
		model.setPass(pass);
		
		boolean verify = model.login(mail, pass);
		
		if(verify) {
			
		}
		
	}

}
