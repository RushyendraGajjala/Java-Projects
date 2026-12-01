package com.rishi.java;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {
	
	@Override
	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		IO.println("Controller in the first servlet!");
		
		String uname = req.getParameter("uname");
		String ucity = req.getParameter("ucity");
		
		RequestDispatcher reqDisp= req.getRequestDispatcher("/SecondServlet");
		
		HttpSession session = req.getSession();
		session.setAttribute("uname", uname);
		session.setAttribute("ucity", ucity);
		
		session.setMaxInactiveInterval(10000);
		
		reqDisp.forward(req, resp);
//		reqDisp.include(req, resp);
		
		PrintWriter writer = resp.getWriter();
		writer.println("<h1>Response from 1st Servlet</h1>");
		writer.close();
		
		
//		IO.println("Controller again First Servlet");
		
	}
}