
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>
</head>

<body style="font-family: Arial; text-align: center;
             background-color: #f2f2f2; padding-top: 100px;">

    <div style="background-color: white; width: 350px;
                margin: auto; padding: 30px; border-radius: 10px;">

        <h2 style="color: green;">Login Successful!</h2>

        <%
            String name = (String) session.getAttribute("uname");
            String mail = (String) session.getAttribute("mail");
            String city = (String) session.getAttribute("city");

            if (name == null || mail == null || city == null) {
                response.sendRedirect("login.jsp");
                return;
            }
        %>

        <h3>Welcome, <%=name%>!</h3>

        <p style="line-height: 1.8;">
            You have successfully logged in.
        </p>

        <p>
            Username: <b><%=name%></b><br><br>
            City: <b><%=city%></b><br><br>
            Email: <b><%=mail%></b>
        </p>

        <p>We're glad to have you back!</p>

        <a href="./Logout"
           style="display: inline-block; padding: 10px 20px;
                  background-color: #dc3545; color: white;
                  text-decoration: none; border-radius: 5px;">
            Logout
        </a>

    </div>

</body>
</html>
