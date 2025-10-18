<%@page import="com.app.servlets.UserBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body><center>
       <h1>
           <%
           UserBean ubean = (UserBean)session.getAttribute("ubean");
           out.println("Wecome "+ubean.getUfname()+"<br><br>");
           %>
       </h1>
       <h2>
       <a href="view2">View Products</a><br><br>
       <a href="logout">Logout</a><br><br>
       </h2>
</body>
</html>