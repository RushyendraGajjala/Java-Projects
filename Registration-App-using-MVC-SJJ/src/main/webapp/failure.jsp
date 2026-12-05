<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Failed</title>
</head>

<body style="font-family: Arial; text-align: center; background-color: #f2f2f2; padding-top: 100px;">
    
    <div style="background-color: white; width: 350px; margin: auto; padding: 30px; border-radius: 10px;">
        <h2 style="color: red;">Registration Failed!</h2>
		<%
			String name = (String) session.getAttribute("uname");
		%>
        <p>Sorry <%=name%>, we could not register your details.</p>
        <p>Please try again.</p>

        <a href="Signup.html" style="display: inline-block; padding: 10px 20px; background-color: #007bff; color: white; text-decoration: none; border-radius: 5px;">
            Try Again
        </a>
    </div>
    
</body>
</html>