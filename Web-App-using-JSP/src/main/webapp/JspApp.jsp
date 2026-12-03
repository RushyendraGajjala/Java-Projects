<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Date" %>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Registration Success</title>
	</head>
	<body>
		<%!
			int age = 23;
			Date date = new Date();
		%>
	
		<%
			String name = request.getParameter("uname");
			String city = request.getParameter("city");
		%>
		
		<h1>JSP Web Application to generate Dynamic Response!</h1>
		<marquee><h2>Welcome <%=name%> from <%=city%>, account created successfully!</h2></marquee>
		<h3>Registered time <%=date%></h3>
	</body>
</html>