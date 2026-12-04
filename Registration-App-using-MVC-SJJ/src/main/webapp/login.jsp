
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login-Form</title>
</head>

<body style="font-family: Arial; background-color: #f2f2f2;">

    <div style="width: 300px; margin: 100px auto; padding: 25px;
                background-color: white; border-radius: 10px;">

        <h2 style="text-align: center;">Login Form</h2>

        <form method="post" action="./Login">

            <label>Email:</label><br>
            <input type="email" name="mail" placeholder="Enter email"
                   style="width: 100%; padding: 8px; margin: 8px 0;"><br>

            <label>Password:</label><br>
            <input type="password" name="pass" placeholder="Enter password"
                   style="width: 100%; padding: 8px; margin: 8px 0;"><br><br>
            <%
            	String error = (String) session.getAttribute("error");
            	if(error != null) {
            		session.removeAttribute("error");
            %>
            <p style="color: red; text-align: center;"><%=error%></p>
            <%
            	}
            %>

            <button type="submit"
                    style="width: 100%; padding: 10px; background-color: #007bff;
                           color: white; border: none; border-radius: 5px;
                           cursor: pointer;">
                Login
            </button>

        </form>

        <p style="text-align: center; margin-top: 20px;">
            Don't have an account?
            <a href="./" style="color: #007bff; text-decoration: none;">
                Sign Up
            </a>
        </p>

    </div>

</body>
</html>
