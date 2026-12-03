<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Registration Successful</title>
	</head>

	<body style="font-family: Arial; text-align: center; background-color: #f2f2f2; padding-top: 100px;">
	
	    <div style="background-color: white; width: 350px; margin: auto; padding: 30px; border-radius: 10px;">
	
	        <h2 style="color: green;">Registration Successful!</h2>
	        <%
	        	String name = (String) session.getAttribute("uname");
	        	String mail = (String) session.getAttribute("mail");
	        %>
	
	        <p style="line-height: 1.8;">Hey <%=name%>, your details have been successfully saved with associating<br>mail of <b><%=mail%></b>.</p>
	
	        <p>Thank you for signing up!</p>
	
	        <a href="/Registration-App-using-MVC-SJJ" style="display: inline-block; padding: 10px 20px; background-color: green; color: white; text-decoration: none; border-radius: 5px;">
	            Back to Signup
	        </a>
	
	    </div>
	
	</body>
</html>