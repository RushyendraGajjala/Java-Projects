package com.rishi.java;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/SecondServlet")
public class SecondSession extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		String uname = (String) session.getAttribute("uname");
		String ucity = (String) session.getAttribute("ucity");
		
		PrintWriter writer = resp.getWriter();
		writer.println("<h1>Response from 2nd Servlet</h1>");
		writer.println("<h2>Uname: "+uname+", city: "+ucity+"</h2>");
		
	}
}
